import java.util.*;

class PageEvent {
    String url;
    String userId;
    String source;

    PageEvent(String url, String userId, String source) {
        this.url = url;
        this.userId = userId;
        this.source = source;
    }
}

public class RealTimeAnalyticsDashboard {

    // pageUrl -> total visit count
    static HashMap<String, Integer> pageViews = new HashMap<>();

    // pageUrl -> unique visitors
    static HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    // traffic source -> count
    static HashMap<String, Integer> trafficSources = new HashMap<>();


    // Process incoming page view event
    public static void processEvent(PageEvent event) {

        // Update page view count
        pageViews.put(event.url,
                pageViews.getOrDefault(event.url, 0) + 1);

        // Track unique visitors
        uniqueVisitors.putIfAbsent(event.url, new HashSet<>());
        uniqueVisitors.get(event.url).add(event.userId);

        // Count traffic sources
        trafficSources.put(event.source,
                trafficSources.getOrDefault(event.source, 0) + 1);
    }


    // Display dashboard
    public static void getDashboard() {

        System.out.println("\n===== REAL-TIME DASHBOARD =====");

        // Find Top 10 pages using PriorityQueue
        PriorityQueue<Map.Entry<String, Integer>> pq =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        pq.addAll(pageViews.entrySet());

        System.out.println("\nTop Pages:");

        int rank = 1;
        while (!pq.isEmpty() && rank <= 10) {

            Map.Entry<String, Integer> page = pq.poll();
            String url = page.getKey();
            int views = page.getValue();
            int unique = uniqueVisitors.get(url).size();

            System.out.println(rank + ". " + url +
                    " - " + views + " views (" + unique + " unique)");

            rank++;
        }

        System.out.println("\nTraffic Sources:");

        for (String source : trafficSources.keySet()) {
            System.out.println(source + " : " + trafficSources.get(source));
        }
    }


    public static void main(String[] args) throws InterruptedException {

        // Simulated incoming events
        processEvent(new PageEvent("/article/breaking-news", "user_123", "google"));
        processEvent(new PageEvent("/article/breaking-news", "user_456", "facebook"));
        processEvent(new PageEvent("/sports/championship", "user_222", "google"));
        processEvent(new PageEvent("/sports/championship", "user_333", "direct"));
        processEvent(new PageEvent("/sports/championship", "user_222", "google"));
        processEvent(new PageEvent("/tech/ai", "user_888", "twitter"));

        // Dashboard refresh every 5 seconds
        getDashboard();
    }
}