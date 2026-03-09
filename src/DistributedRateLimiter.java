import java.util.*;

class TokenBucket {

    int tokens;
    int maxTokens;
    long lastRefillTime;
    int refillRate; // tokens per second

    TokenBucket(int maxTokens, int refillRate) {
        this.maxTokens = maxTokens;
        this.tokens = maxTokens;
        this.refillRate = refillRate;
        this.lastRefillTime = System.currentTimeMillis();
    }

    // Refill tokens based on time passed
    void refill() {

        long now = System.currentTimeMillis();
        long seconds = (now - lastRefillTime) / 1000;

        int tokensToAdd = (int) (seconds * refillRate);

        if (tokensToAdd > 0) {
            tokens = Math.min(maxTokens, tokens + tokensToAdd);
            lastRefillTime = now;
        }
    }

    // Try to consume a token
    synchronized boolean allowRequest() {

        refill();

        if (tokens > 0) {
            tokens--;
            return true;
        }

        return false;
    }

    int getRemainingTokens() {
        return tokens;
    }
}

public class DistributedRateLimiter {

    // clientId -> token bucket
    static HashMap<String, TokenBucket> clients = new HashMap<>();

    static final int MAX_REQUESTS = 1000;
    static final int REFILL_RATE = 1000 / 3600; // tokens per second


    public static void checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId,
                new TokenBucket(MAX_REQUESTS, REFILL_RATE));

        TokenBucket bucket = clients.get(clientId);

        if (bucket.allowRequest()) {

            System.out.println("Allowed (" +
                    bucket.getRemainingTokens() +
                    " requests remaining)");

        } else {

            System.out.println("Denied (Rate limit exceeded)");
        }
    }


    public static void getRateLimitStatus(String clientId) {

        TokenBucket bucket = clients.get(clientId);

        if (bucket == null) {
            System.out.println("No data for client");
            return;
        }

        int used = MAX_REQUESTS - bucket.getRemainingTokens();

        System.out.println("{used: " + used +
                ", limit: " + MAX_REQUESTS +
                ", remaining: " + bucket.getRemainingTokens() + "}");
    }


    public static void main(String[] args) {

        String client = "abc123";

        // simulate requests
        for (int i = 0; i < 5; i++) {
            checkRateLimit(client);
        }

        getRateLimitStatus(client);
    }
}