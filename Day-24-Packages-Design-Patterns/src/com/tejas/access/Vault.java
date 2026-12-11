package com.tejas.access;

public class Vault {
    public String pub = "public";
    protected String prot = "protected";
    String pkg = "default (package-private)";
    private String priv = "private";

    public String readPrivate() {
        return priv;       // private tak pahunchne ka raasta: public getter
    }
}
