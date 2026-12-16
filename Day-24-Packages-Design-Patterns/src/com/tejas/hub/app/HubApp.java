package com.tejas.hub.app;

import com.tejas.hub.core.NotificationHub;
import com.tejas.hub.model.Notification;

import java.util.Map;
import java.util.TreeMap;

public class HubApp {
    public static void main(String[] args) {
        System.out.println("===== SMART NOTIFICATION HUB =====");

        NotificationHub hub = NotificationHub.getInstance();
        System.out.println("Same hub instance: " + (hub == NotificationHub.getInstance()));

        // Observer 1: console log
        hub.addListener((channel, result) -> System.out.println("[LOG] " + result));

        // Observer 2: channel-wise statistics
        Map<String, Integer> stats = new TreeMap<>();
        hub.addListener((channel, result) -> stats.merge(channel, 1, Integer::sum));

        System.out.println("\n--- Strategy: PLAIN ---");
        hub.send("email", new Notification("Aarav", "Welcome to Java Day 24", 1));
        hub.send("sms", new Notification("Diya", "Your OTP is 482913 valid for 5 minutes", 3));

        System.out.println("\n--- Strategy: SHOUT (uppercase) ---");
        hub.setFormatter(msg -> msg.toUpperCase());
        hub.send("push", new Notification("Kabir", "Server is down", 3));

        System.out.println("\n--- Strategy: TAGGED ---");
        hub.setFormatter(msg -> "[INFO] " + msg);
        hub.send("email", new Notification("Meera", "Weekly report ready", 2));

        System.out.println("\n--- Error handling ---");
        try {
            hub.send("fax", new Notification("Rohan", "Hello", 1));
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Total sent: " + hub.getSentCount());
        System.out.println("Per channel: " + stats);
    }
}
