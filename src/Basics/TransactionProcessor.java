package Basics;

import java.util.*;

public class TransactionProcessor {

    static class Transaction {
        String logId;
        String tid;
        String acc;
        double amount;

        Transaction(String logId, String tid, String acc, double amount) {
            this.logId = logId;
            this.tid = tid;
            this.acc = acc;
            this.amount = amount;
        }
    }

    public static void processTransactions(List<String> requests) {
        // Stores first seen valid transaction by ID
        Map<String, Transaction> processedTxns = new HashMap<>();
        // Stores running balance for each account
        Map<String, Double> accountBalances = new HashMap<>();

        List<String> duplicates = new ArrayList<>();
        List<String> conflicts = new ArrayList<>();

        for (String req : requests) {
            // Split by whitespace (handles spaces or tabs)
            String[] parts = req.trim().split("\\s+");
            if (parts.length < 4) continue;

            String logId = parts[0];
            String tid = parts[1];
            String acc = parts[2];
            double amount = Double.parseDouble(parts[3]);

            if (!processedTxns.containsKey(tid)) {
                // 1. New valid transaction
                processedTxns.put(tid, new Transaction(logId, tid, acc, amount));
                accountBalances.put(acc, accountBalances.getOrDefault(acc, 0.0) + amount);
            } else {
                Transaction existing = processedTxns.get(tid);
                // Check if account and amount match
                if (existing.acc.equals(acc) && Double.compare(existing.amount, amount) == 0) {
                    // 2. Exact Duplicate
                    duplicates.add(logId);
                } else {
                    // 3. Conflict (same ID, different details)
                    conflicts.add("LogID: " + logId+ ", Transaction ID: " + tid + " (Existing: " + existing.acc + " " + existing.amount +
                            " | Incoming: " + acc + " " + amount + ")");
                }
            }
        }

        // Display Results
        System.out.println("Duplicates Ignored: " + duplicates);
        System.out.println("Conflicts Detected: ");
        for(String s : conflicts){
            System.out.println(s);
        }
        System.out.println("\nUpdated Account Details:");
        accountBalances.forEach((acc, balance) ->
                System.out.printf("Account: %-8s | Balance: %.2f%n", acc, balance)
        );
    }

    public static void main(String[] args) {
        List<String> requests = Arrays.asList(
                "L001 trn1 userA 200",
                "L002 trn2 userB 500",
                "L003 trn1 userA 200",   // Duplicate
                "L004 trn3 userA -50",   // Valid withdrawal/debit
                "L005 trn2 userB 900",   // Conflict (amount differs)
                "L006 trn1 userC 200",    // Conflict (account differs)
                "L007 trn4 userA 1000",
                "L008 trn5 userB -234",
                "L009 trn4 userA -178",   // Conflict (amount differs)
                "L0010 trn6 userB 1000",
                "L0011 trn7 userD 10000",
                "L0012 trn6 userB 1000",  // Duplicate
                "L0013 trn6 userB 1000",  // Duplicate
                "L0014 trn6 userB 1000"   // Duplicate
        );

        processTransactions(requests);
    }
}
