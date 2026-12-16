package com.tejas.hub.channel;

import com.tejas.hub.model.Notification;

@FunctionalInterface
public interface Channel {
    String send(Notification n);
}
