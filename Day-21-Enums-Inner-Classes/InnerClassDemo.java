import java.util.Scanner;

public class InnerClassDemo {
    public static void main(String[] args) {
        // 1. Static nested class
        OuterClass outer = new OuterClass();
        outer.sayHi();

        OuterClass.StaticNested staticNested = new OuterClass.StaticNested();
        System.out.println("Static nested value: " + staticNested.getValue());

        // 2. Non-static inner class
        OuterClass outerWithInner = new OuterClass();
        OuterClass.Inner inner = outerWithInner.new Inner();
        inner.display();

        // 3. Local class inside a method
        outerWithInner.createLocalClass();

        // 4. Anonymous class
        Greeting greet = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Anonymous class: Hello there!");
            }
        };
        greet.sayHello();

        // 5. Lambda (replacement for functional-interface anonymous class)
        Greeting lambdaGreet = () -> System.out.println("Lambda: Hello via lambda!");
        lambdaGreet.sayHello();

        // 6. Multiple inner classes used together
        OuterClass.Inner inner2 = outerWithInner.new Inner();
        outerWithInner.compareInnerInner(inner, inner2);
    }

    @FunctionalInterface
    interface Greeting {
        void sayHello();
    }

    static class OuterClass {
        private static int staticCount = 0;
        private int instanceCount = 0;

        public void sayHi() {
            System.out.println("Outer class says hi");
            staticCount++;
            instanceCount++;
        }

        public int getStaticCount() {
            return staticCount;
        }

        public int getInstanceCount() {
            return instanceCount;
        }

        /* ---- Static nested class ---- */
        static class StaticNested {
            public int getValue() {
                return OuterClass.staticCount; // can access static members only
            }
        }

        /* ---- Non-static inner class ---- */
        class Inner {
            public void display() {
                System.out.println("Inner class says hi");
                System.out.println("  outer staticCount = " + staticCount);
                System.out.println("  outer instanceCount = " + instanceCount);
                instanceCount++;
            }
        }

        /* ---- Local class inside a method ---- */
        public void createLocalClass() {
            final int factor = 10; // effectively final

            class LocalMath {
                public int multiply(int n) {
                    return n * factor; // accesses local variable
                }
            }

            LocalMath math = new LocalMath();
            System.out.println("Local class: 7 * factor = " + math.multiply(7));
        }

        /* ---- Using multiple instances of an inner class ---- */
        public void compareInnerInner(Inner a, Inner b) {
            a.display();
            b.display();
            System.out.println("They share the same enclosing outer instance.");
        }
    }
}