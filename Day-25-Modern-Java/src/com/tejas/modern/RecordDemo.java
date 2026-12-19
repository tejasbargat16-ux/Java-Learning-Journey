package com.tejas.modern;

import java.util.*;

public class RecordDemo {

    record Point(int x, int y) { }

    record Student(String name, int marks) {
        Student {                                   // compact constructor
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Name required");
            }
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be 0-100");
            }
            name = name.strip();                    // normalize
        }

        String grade() {
            return marks >= 85 ? "A" : marks >= 60 ? "B" : "C";
        }

        static Student of(String csv) {             // static factory
            String[] p = csv.split(",");
            return new Student(p[0], Integer.parseInt(p[1].strip()));
        }
    }

    interface Describable {
        String describe();
    }

    record Book(String title, int pages) implements Describable {
        public String describe() {
            return title + " (" + pages + " pages)";
        }
    }

    public static void main(String[] args) {
        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4);
        System.out.println("1. toString : " + p1);
        System.out.println("   x() = " + p1.x() + ", y() = " + p1.y());
        System.out.println("2. equals : " + p1.equals(p2) + ", == : " + (p1 == p2));
        System.out.println("   hashCode equal: " + (p1.hashCode() == p2.hashCode()));
        Set<Point> set = new HashSet<>(List.of(p1, p2));
        System.out.println("   HashSet size: " + set.size());

        Student s = Student.of("  Aarav , 85");
        System.out.println("3. " + s + " grade=" + s.grade());

        try {
            new Student("Diya", 150);
        } catch (IllegalArgumentException ex) {
            System.out.println("4. Error: " + ex.getMessage());
        }

        Describable d = new Book("Effective Java", 416);
        System.out.println("5. " + d.describe());

        List<Student> list = new ArrayList<>(List.of(
                new Student("Kabir", 72),
                new Student("Aarav", 85),
                new Student("Meera", 91)));
        list.sort(Comparator.comparingInt(Student::marks).reversed());
        System.out.println("6. Sorted by marks desc: "
                + list.stream().map(Student::name).toList());

        record Pair(String key, int value) { }      // local record
        var pairs = List.of(new Pair("a", 1), new Pair("b", 2));
        System.out.println("7. Local record: " + pairs);
    }
}