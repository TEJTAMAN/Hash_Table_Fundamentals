import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEnd = false;
}

public class AutocompleteSystem {

    TrieNode root = new TrieNode();

    // query -> frequency
    HashMap<String, Integer> frequencyMap = new HashMap<>();


    // Insert query into Trie
    public void insert(String query) {

        TrieNode node = root;

        for (char c : query.toCharArray()) {

            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }

        node.isEnd = true;

        frequencyMap.put(query,
                frequencyMap.getOrDefault(query, 0) + 1);
    }


    // Search node for prefix
    private TrieNode searchPrefix(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {

            if (!node.children.containsKey(c))
                return null;

            node = node.children.get(c);
        }

        return node;
    }


    // DFS to collect queries
    private void collectQueries(TrieNode node, String prefix,
                                List<String> results) {

        if (node == null) return;

        if (node.isEnd)
            results.add(prefix);

        for (char c : node.children.keySet()) {

            collectQueries(node.children.get(c),
                    prefix + c,
                    results);
        }
    }


    // Get Top 10 suggestions
    public List<String> search(String prefix) {

        TrieNode node = searchPrefix(prefix);

        List<String> results = new ArrayList<>();

        collectQueries(node, prefix, results);

        // sort by frequency
        results.sort((a, b) ->
                frequencyMap.get(b) - frequencyMap.get(a));

        if (results.size() > 10)
            return results.subList(0, 10);

        return results;
    }


    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        system.insert("java tutorial");
        system.insert("javascript");
        system.insert("java download");
        system.insert("java tutorial");
        system.insert("java 21 features");
        system.insert("java 21 features");
        system.insert("java 21 features");

        List<String> suggestions = system.search("jav");

        System.out.println("Suggestions:");

        int rank = 1;
        for (String s : suggestions) {

            System.out.println(rank + ". " + s +
                    " (" + system.frequencyMap.get(s) + " searches)");

            rank++;
        }
    }
}