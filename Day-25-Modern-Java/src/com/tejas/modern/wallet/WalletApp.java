package com.tejas.modern.wallet;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class WalletApp {
    public static void main(String[] args) {
        var wallet = new Wallet("Tejas", 1000);

        // Yahan var nahi: mixed record types ka inferred type confusing ho jaata hai
        List<Transaction> transactions = List.of(
                new Transaction.Deposit(500, "Scholarship"),
                new Transaction.Withdrawal(200, "Books"),
                new Transaction.Transfer(300, "ACC-42"),
                new Transaction.Withdrawal(2000, "Laptop"),
                new Transaction.Deposit(150, "Freelance"));

        System.out.println("===== SMART WALLET =====");
        System.out.println("Opening balance: " + wallet.getBalance());

        System.out.println("\n--- Processing ---");
        for (var t : transactions) {
            System.out.println(wallet.apply(t));
        }

        System.out.println();
        System.out.print(wallet.statement());

        System.out.println("\n--- Totals by type (successful only) ---");
        Map<String, Integer> totals = wallet.getHistory().stream()
                .collect(Collectors.groupingBy(t -> t.getClass().getSimpleName(),
                        TreeMap::new, Collectors.summingInt(Transaction::amount)));
        totals.forEach((type, sum) -> System.out.println(type + " : " + sum));

        wallet.getHistory().stream()
                .max(Comparator.comparingInt(Transaction::amount))
                .ifPresent(t -> System.out.println("Biggest: " + t));

        System.out.println("\n--- Safety checks ---");
        System.out.println("Records equal by value: "
                + new Transaction.Deposit(500, "Scholarship").equals(transactions.get(0)));
        try {
            wallet.getHistory().add(transactions.get(0));
        } catch (UnsupportedOperationException ex) {
            System.out.println("History is read-only: UnsupportedOperationException");
        }
        try {
            new Transaction.Deposit(-50, "Oops");
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation: " + ex.getMessage());
        }
    }
}