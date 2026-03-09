import java.util.*;

class Transaction {

    int id;
    int amount;
    String merchant;
    String account;
    int time; // minutes since start of day

    Transaction(int id, int amount, String merchant, String account, int time) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
        this.time = time;
    }
}

public class TransactionAnalyzer {

    // CLASSIC TWO SUM
    public static void findTwoSum(List<Transaction> transactions, int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                System.out.println("Two-Sum Pair: (" +
                        other.id + ", " + t.id + ")");
            }

            map.put(t.amount, t);
        }
    }


    // TWO SUM WITH TIME WINDOW (1 hour = 60 min)
    public static void findTwoSumWithTimeWindow(List<Transaction> transactions, int target) {

        HashMap<Integer, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                for (Transaction other : map.get(complement)) {

                    if (Math.abs(t.time - other.time) <= 60) {

                        System.out.println("Two-Sum within 1hr: (" +
                                other.id + ", " + t.id + ")");
                    }
                }
            }

            map.putIfAbsent(t.amount, new ArrayList<>());
            map.get(t.amount).add(t);
        }
    }


    // DUPLICATE DETECTION
    public static void detectDuplicates(List<Transaction> transactions) {

        HashMap<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }

        for (String key : map.keySet()) {

            List<Transaction> list = map.get(key);

            if (list.size() > 1) {

                System.out.println("Duplicate transactions for " + key);

                for (Transaction t : list)
                    System.out.println("ID: " + t.id + " Account: " + t.account);
            }
        }
    }


    // K-SUM (Recursive)
    public static void findKSum(List<Transaction> transactions,
                                int start, int k, int target,
                                List<Transaction> current) {

        if (k == 0 && target == 0) {

            System.out.print("K-Sum Combination: ");

            for (Transaction t : current)
                System.out.print(t.id + " ");

            System.out.println();
            return;
        }

        if (k == 0 || start >= transactions.size())
            return;

        for (int i = start; i < transactions.size(); i++) {

            current.add(transactions.get(i));

            findKSum(transactions,
                    i + 1,
                    k - 1,
                    target - transactions.get(i).amount,
                    current);

            current.remove(current.size() - 1);
        }
    }


    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, 500, "StoreA", "acc1", 600));
        transactions.add(new Transaction(2, 300, "StoreB", "acc2", 615));
        transactions.add(new Transaction(3, 200, "StoreC", "acc3", 630));
        transactions.add(new Transaction(4, 500, "StoreA", "acc4", 640));

        System.out.println("Classic Two Sum:");
        findTwoSum(transactions, 500);

        System.out.println("\nTwo Sum within 1 hour:");
        findTwoSumWithTimeWindow(transactions, 500);

        System.out.println("\nDuplicate Detection:");
        detectDuplicates(transactions);

        System.out.println("\nK-Sum (k=3, target=1000):");
        findKSum(transactions, 0, 3, 1000, new ArrayList<>());
    }
}