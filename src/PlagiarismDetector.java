import java.util.*;

public class PlagiarismDetector {

    // HashMap to store ngram -> list of document IDs
    static HashMap<String, Set<String>> ngramIndex = new HashMap<>();

    static int N = 5; // size of n-gram

    // Function to generate n-grams
    public static List<String> generateNGrams(String text) {
        List<String> ngrams = new ArrayList<>();

        String[] words = text.toLowerCase().split("\\s+");

        for (int i = 0; i <= words.length - N; i++) {
            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < N; j++) {
                gram.append(words[i + j]).append(" ");
            }

            ngrams.add(gram.toString().trim());
        }

        return ngrams;
    }

    // Add document to database
    public static void addDocument(String docId, String text) {

        List<String> ngrams = generateNGrams(text);

        for (String gram : ngrams) {

            ngramIndex.putIfAbsent(gram, new HashSet<>());

            ngramIndex.get(gram).add(docId);
        }
    }

    // Analyze document for plagiarism
    public static void analyzeDocument(String docId, String text) {

        List<String> ngrams = generateNGrams(text);

        HashMap<String, Integer> matchCount = new HashMap<>();

        for (String gram : ngrams) {

            if (ngramIndex.containsKey(gram)) {

                for (String existingDoc : ngramIndex.get(gram)) {

                    matchCount.put(existingDoc,
                            matchCount.getOrDefault(existingDoc, 0) + 1);
                }
            }
        }

        System.out.println("Extracted " + ngrams.size() + " n-grams");

        for (String doc : matchCount.keySet()) {

            int matches = matchCount.get(doc);

            double similarity = (matches * 100.0) / ngrams.size();

            System.out.println("Matches with " + doc + ": " + matches);
            System.out.println("Similarity: " + similarity + "%");

            if (similarity > 60)
                System.out.println("PLAGIARISM DETECTED\n");
            else if (similarity > 10)
                System.out.println("Suspicious\n");
        }
    }

    public static void main(String[] args) {

        // Existing essays
        String essay1 = "machine learning is used in many applications like spam filtering and recommendation systems";

        String essay2 = "machine learning is widely used in recommendation systems and spam filtering";

        // Add them to database
        addDocument("essay_089.txt", essay1);
        addDocument("essay_092.txt", essay2);

        // New submission
        String newEssay = "machine learning is widely used in recommendation systems and spam filtering today";

        analyzeDocument("essay_123.txt", newEssay);
    }
}