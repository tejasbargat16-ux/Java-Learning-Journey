package com.tejas.practice;

import java.util.*;
import java.util.function.Consumer;

public class PracticeSolutions {

    // P1
    static class Account {
        private int balance;

        void deposit(int amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            balance += amount;
        }

        int getBalance() { return balance; }
    }

    // P2
    interface Animal { String sound(); }
    static class Dog implements Animal { public String sound() { return "Woof"; } }
    static class Cat implements Animal { public String sound() { return "Meow"; } }

    static Optional<Animal> createAnimal(String type) {
        switch (type.toLowerCase()) {
            case "dog": return Optional.of(new Dog());
            case "cat": return Optional.of(new Cat());
            default:    return Optional.empty();
        }
    }

    // P3
    static List<String> sortWith(List<String> items, Comparator<String> strategy) {
        List<String> copy = new ArrayList<>(items);
        copy.sort(strategy);
        return copy;
    }

    // P4
    static class Thermostat {
        private final List<Consumer<Integer>> subscribers = new ArrayList<>();

        void subscribe(Consumer<Integer> c) { subscribers.add(c); }

        void setTemp(int temp) {
            for (Consumer<Integer> c : subscribers) {
                c.accept(temp);
            }
        }
    }

    // P5
    static class Lazy {
        private static volatile Lazy instance;

        private Lazy() { }

        static Lazy get() {
            if (instance == null) {
                synchronized (Lazy.class) {
                    if (instance == null) {
                        instance = new Lazy();
                    }
                }
            }
            return instance;
        }
    }

    public static void main(String[] args) {
        // P1
        Account acc = new Account();
        acc.deposit(100);
        acc.deposit(50);
        String msg;
        try {
            acc.deposit(-5);
            msg = "accepted";
        } catch (IllegalArgumentException ex) {
            msg = "rejected: " + ex.getMessage();
        }
        System.out.println("P1: balance=" + acc.getBalance() + ", " + msg);

        // P2
        String r1 = createAnimal("dog").map(Animal::sound).orElse("no such animal");
        String r2 = createAnimal("CAT").map(Animal::sound).orElse("no such animal");
        String r3 = createAnimal("cow").map(Animal::sound).orElse("no such animal");
        System.out.println("P2: " + r1 + " | " + r2 + " | " + r3);

        // P3
        List<String> fruits = Arrays.asList("banana", "apple", "pear");
        System.out.println("P3: " + sortWith(fruits, Comparator.comparingInt(String::length))
                + " | " + sortWith(fruits, Comparator.naturalOrder()));

        // P4
        List<String> log = new ArrayList<>();
        Thermostat thermostat = new Thermostat();
        thermostat.subscribe(temp -> { if (temp > 30) log.add("Fan ON at " + temp); });
        thermostat.subscribe(temp -> { if (temp > 30) log.add("Alarm at " + temp); });
        thermostat.setTemp(25);
        thermostat.setTemp(32);
        System.out.println("P4: " + log);

        // P5
        Set<Lazy> seen = Collections.synchronizedSet(new HashSet<Lazy>());
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Thread t = new Thread(() -> seen.add(Lazy.get()));
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("P5: distinct instances across 4 threads = " + seen.size());
    }
}
