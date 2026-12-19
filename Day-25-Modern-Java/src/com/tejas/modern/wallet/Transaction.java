package com.tejas.modern.wallet;

public sealed interface Transaction
        permits Transaction.Deposit, Transaction.Withdrawal, Transaction.Transfer {

    int amount();

    record Deposit(int amount, String source) implements Transaction {
        public Deposit {
            Transaction.checkPositive(amount);
        }
    }

    record Withdrawal(int amount, String reason) implements Transaction {
        public Withdrawal {
            Transaction.checkPositive(amount);
        }
    }

    record Transfer(int amount, String toAccount) implements Transaction {
        public Transfer {
            Transaction.checkPositive(amount);
        }
    }

    static int checkPositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        return amount;
    }
}