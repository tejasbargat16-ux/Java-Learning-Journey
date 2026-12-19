package com.tejas.modern;

import java.util.Arrays;
import java.util.List;

public class SealedDemo {

    // ---- sealed interface + records ----
    sealed interface Shape permits Circle, Rectangle, Triangle { }
    record Circle(double radius) implements Shape { }
    record Rectangle(double width, double height) implements Shape { }
    record Triangle(double base, double height) implements Shape { }

    static double area(Shape s) {
        if (s instanceof Circle c) {
            return Math.PI * c.radius() * c.radius();
        } else if (s instanceof Rectangle r) {
            return r.width() * r.height();
        } else if (s instanceof Triangle t) {
            return 0.5 * t.base() * t.height();
        }
        throw new IllegalStateException("Unknown shape");   // sealed hone se practically unreachable
    }

    // ---- sealed class: final / non-sealed ----
    static abstract sealed class Vehicle permits Car, Bike, Truck {
        abstract int wheels();
    }
    static final class Car extends Vehicle {
        @Override int wheels() { return 4; }
    }
    static final class Bike extends Vehicle {
        @Override int wheels() { return 2; }
    }
    static non-sealed class Truck extends Vehicle {     // non-sealed: aage extend kar sakte hain
        @Override int wheels() { return 6; }
    }
    static class MiniTruck extends Truck {
        @Override int wheels() { return 4; }
    }

    public static void main(String[] args) {
        System.out.println("1. Areas:");
        List<Shape> shapes = List.of(new Circle(1), new Rectangle(2, 3), new Triangle(4, 5));
        for (Shape s : shapes) {
            System.out.printf("   %s -> area %.2f%n", s, area(s));
        }

        Object o = "Hello Java 17";
        if (o instanceof String str && str.length() > 5) {
            System.out.println("2. String of length " + str.length() + ": " + str.toUpperCase());
        }

        List<Vehicle> vehicles = List.of(new Car(), new Bike(), new Truck(), new MiniTruck());
        int total = 0;
        for (Vehicle v : vehicles) {
            total += v.wheels();
        }
        System.out.println("3. Total wheels: " + total);

        System.out.println("4. Shape.isSealed(): " + Shape.class.isSealed());
        System.out.println("   permitted: " + Arrays.stream(Shape.class.getPermittedSubclasses())
                .map(Class::getSimpleName).toList());
    }
}