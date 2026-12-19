package com.tejas.modern.wallet;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private final String owner;
    private int balance;
    private final List<Transaction> history = new ArrayList<>();

    public Wallet(String owner, int openingBalance) {
        this.owner = owner;
        this.balance = openingBalance;
    }

    public String apply(Transaction t) {
        if (t instanceof Transaction.Deposit d) {
            balance += d.amount();
            history.add(t);
            return "Deposited " + d.amount() + " from " + d.source();
        }
        if (t instanceof Transaction.Withdrawal w) {
            if (w.amount() > balance) {
                return declined(w.amount());
            }
            balance -= w.amount();
            history.add(t);
            return "Withdrew " + w.amount() + " for " + w.reason();
        }
        if (t instanceof Transaction.Transfer tr) {
            if (tr.amount() > balance) {
                return declined(tr.amount());
            }
            balance -= tr.amount();
            history.add(t);
            return "Transferred " + tr.amount() + " to " + tr.toAccount();
        }
        throw new IllegalStateException("Unknown transaction type");
    }

    private String declined(int needed) {
        return "DECLINED: insufficient balance (needs " + needed + ", has " + balance + ")";
    }

    public int getBalance() {
        return balance;
    }

    public List<Transaction> getHistory() {
        return List.copyOf(history);      // read-only copy
    }

    public String statement() {
        return """
                ===== STATEMENT =====
                Owner   : %s
                Balance : %d
                Txns    : %d
                =====================
                """.formatted(owner, balance, history.size());
    }
}