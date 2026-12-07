import java.util.Arrays;

public class StaticFinalDemo {

    static class Student {
        static int totalStudents = 0;                // sabke liye ek copy
        static final String COLLEGE = "TGPCET";      // constant

        private final String name;                   // final instance field
        private int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
            totalStudents++;
        }

        static void showTotal() {
            System.out.println("   Total students (static method): " + totalStudents);
        }

        void show() {
            System.out.println("   " + name + " | " + marks + " | " + COLLEGE);
        }
    }

    static class Base {
        final void lock() { System.out.println("   Base.lock (cannot be overridden)"); }
        void open() { System.out.println("   Base.open"); }
        static void hello() { System.out.println("   Base static hello"); }
    }

    static class Derived extends Base {
        // void lock() { }   // COMPILE ERROR: cannot override final method
        @Override void open() { System.out.println("   Derived.open"); }
        static void hello() { System.out.println("   Derived static hello"); }  // hiding
    }

    public static void main(String[] args) {
        System.out.println("1. static variable shared by all objects:");
        Student s1 = new Student("Aarav", 80);
        Student s2 = new Student("Diya", 90);
        s1.show();
        s2.show();
        Student.showTotal();

        System.out.println("2. final method and method hiding:");
        Base b = new Derived();
        b.lock();
        b.open();     // overriding -> object ka type dekhta hai (Derived)
        b.hello();    // static -> reference ka type dekhta hai (Base)

        final int[] arr = {1, 2, 3};
        // arr = new int[5];   // COMPILE ERROR: reference final hai
        arr[0] = 99;           // allowed: andar ka data badal sakta hai
        System.out.println("3. final reference, mutable content: " + Arrays.toString(arr));
    }
}
