package com.tejas.access;

public class AccessDemo {
    public static void main(String[] args) {
        Vault v = new Vault();   // same package
        System.out.println("1. public    : " + v.pub);
        System.out.println("2. protected : " + v.prot);
        System.out.println("3. default   : " + v.pkg);
        // System.out.println(v.priv);   // COMPILE ERROR: priv has private access in Vault
        System.out.println("4. private via getter : " + v.readPrivate());
    }
}
