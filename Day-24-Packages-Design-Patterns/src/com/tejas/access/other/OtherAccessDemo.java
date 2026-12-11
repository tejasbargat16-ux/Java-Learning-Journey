package com.tejas.access.other;

import com.tejas.access.Vault;

public class OtherAccessDemo {

    // Subclass, lekin DUSRE package mein
    static class Child extends Vault {
        void show() {
            System.out.println("   public    : " + pub);
            System.out.println("   protected : " + prot);   // inherit hua hai, allowed
            // System.out.println(pkg);    // COMPILE ERROR: default sirf same package mein
            // System.out.println(priv);   // COMPILE ERROR: private
        }
    }

    public static void main(String[] args) {
        Vault v = new Vault();
        System.out.println("1. Non-subclass in another package -> only public: " + v.pub);
        // v.prot  -> COMPILE ERROR: protected, subclass ya same package chahiye

        System.out.println("2. Subclass in another package:");
        new Child().show();
    }
}
