package com.tejas.hub.channel;

public final class ChannelFactory {

    private ChannelFactory() { }

    public static Channel create(String type) {
        switch (type.toUpperCase()) {
            case "EMAIL":
                return n -> "EMAIL -> " + n.getRecipient() + " : " + n.getMessage();
            case "SMS":
                return n -> "SMS   -> " + n.getRecipient() + " : " + shorten(n.getMessage(), 15);
            case "PUSH":
                return n -> "PUSH  -> " + n.getRecipient() + " : " + n.getMessage();
            default:
                throw new IllegalArgumentException("Unknown channel: " + type);
        }
    }

    // package-private helper: is package ke bahar kisi ko nahi dikhta
    static String shorten(String text, int max) {
        return text.length() <= max ? text : text.substring(0, max) + "...";
    }
}
