package com.tejas.hub.core;

import com.tejas.hub.channel.Channel;
import com.tejas.hub.channel.ChannelFactory;
import com.tejas.hub.model.Notification;

import java.util.ArrayList;
import java.util.List;

public class NotificationHub {

    @FunctionalInterface
    public interface Formatter {                 // Strategy
        String format(String message);
    }

    @FunctionalInterface
    public interface DeliveryListener {          // Observer
        void onDelivered(String channelName, String result);
    }

    private static final NotificationHub INSTANCE = new NotificationHub();   // Singleton

    private final List<DeliveryListener> listeners = new ArrayList<>();
    private Formatter formatter = msg -> msg;    // default strategy: as-is
    private int sentCount = 0;

    private NotificationHub() { }

    public static NotificationHub getInstance() {
        return INSTANCE;
    }

    public void setFormatter(Formatter formatter) {
        this.formatter = formatter;
    }

    public void addListener(DeliveryListener listener) {
        listeners.add(listener);
    }

    public void send(String channelType, Notification n) {
        Channel channel = ChannelFactory.create(channelType);        // Factory
        Notification formatted = new Notification(
                n.getRecipient(), formatter.format(n.getMessage()), n.getPriority());
        String result = channel.send(formatted);
        sentCount++;
        for (DeliveryListener l : listeners) {
            l.onDelivered(channelType.toUpperCase(), result);
        }
    }

    public int getSentCount() {
        return sentCount;
    }
}
