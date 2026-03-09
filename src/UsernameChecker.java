import java.util.*;

public class UsernameChecker {

    // username -> userId
    private HashMap<String, Integer> usernameMap;

    // username -> attempt count
    private HashMap<String, Integer> attemptFrequency;

    public UsernameChecker() {
        usernameMap = new HashMap<>();
        attemptFrequency = new HashMap<>();
    }

    // Register a username
    public void registerUser(String username, int userId) {
        usernameMap.put(username, userId);
    }

    // Check availability
    public boolean checkAvailability(String username) {

        // update attempt frequency
        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !usernameMap.containsKey(username);
    }

    // Suggest alternatives
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;

            if (!usernameMap.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        // Replace underscore with dot
        String modified = username.replace("_", ".");
        if (!usernameMap.containsKey(modified)) {
            suggestions.add(modified);
        }

        return suggestions;
    }

    // Get most attempted username
    public String getMostAttempted() {

        String mostAttempted = "";
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        UsernameChecker system = new UsernameChecker();

        // existing users
        system.registerUser("mayank", 101);
        system.registerUser("admin", 1);

        // check availability
        System.out.println("mayank available? " +
                system.checkAvailability("mayank"));

        System.out.println("Taman available? " +
                system.checkAvailability("Taman"));

        // suggestions
        System.out.println("Suggestions for Mayank: " +
                system.suggestAlternatives("Mayank"));

        // simulate attempts
        system.checkAvailability("admin");
        system.checkAvailability("admin");
        system.checkAvailability("admin");

        // most attempted
        System.out.println("Most attempted username: " +
                system.getMostAttempted());
    }
}