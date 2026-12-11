package com.tejas.hub.model;

public final class Notification {
    private final String recipient;
    private final String message;
    private final int priority;      // 1 = low ... 3 = high

    public Notification(String recipient, String message, int priority) {
        if (priority < 1 || priority > 3) {
            throw new IllegalArgumentException("Priority must be 1-3");
        }
        this.recipient = recipient;
        this.message = message;
        this.priority = priority;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public int getPriority() { return priority; }
}
