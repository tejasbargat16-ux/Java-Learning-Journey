public class InitOrderDemo {

    static class Parent {
        static { System.out.println("   Parent static block"); }
        { System.out.println("   Parent instance block"); }
        Parent() { System.out.println("   Parent constructor"); }
    }

    static class Child extends Parent {
        static { System.out.println("   Child static block"); }
        { System.out.println("   Child instance block"); }
        Child() { System.out.println("   Child constructor"); }
    }

    static class Lazy {
        static final int CONSTANT = 100;                      // compile-time constant
        static final int COMPUTED = Integer.parseInt("200");  // runtime value
        static { System.out.println("   Lazy static block runs"); }
    }

    public static void main(String[] args) {
        System.out.println("1. Creating first Child:");
        new Child();
        System.out.println("2. Creating second Child:");
        new Child();
        System.out.println("3. Accessing Lazy.CONSTANT = " + Lazy.CONSTANT);
        System.out.println("4. Accessing Lazy.COMPUTED:");
        System.out.println("   value = " + Lazy.COMPUTED);
    }
}
