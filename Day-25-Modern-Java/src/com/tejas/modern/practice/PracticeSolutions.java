package com.tejas.modern.practice;

import java.util.*;
import java.util.stream.Collectors;

public class PracticeSolutions {

    // P1
    static String quarter(int month) {
        return switch (month) {
            case 1, 2, 3 -> "Q1";
            case 4, 5, 6 -> "Q2";
            case 7, 8, 9 -> "Q3";
            case 10, 11, 12 -> "Q4";
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
    }

    // P2
    record Employee(String name, String dept, int salary) { }

    // P4
    sealed interface Result permits Ok, Err { }
    record Ok(int value) implements Result { }
    record Err(String message) implements Result { }

    static Result divide(int a, int b) {
        if (b == 0) {
            return new Err("Division by zero");
        }
        return new Ok(a / b);
    }

    static String describe(Result r) {
        if (r instanceof Ok ok) {
            return "OK " + ok.value();
        }
        if (r instanceof Err err) {
            return "ERROR " + err.message();
        }
        throw new IllegalStateException();
    }

    public static void main(String[] args) {
        // P1
        System.out.println("P1: " + quarter(2) + " " + quarter(5) + " "
                + quarter(8) + " " + quarter(11));

        // P2
        List<Employee> staff = List.of(
                new Employee("Aarav", "IT", 60000),
                new Employee("Diya", "IT", 75000),
                new Employee("Rohan", "HR", 45000),
                new Employee("Meera", "HR", 50000),
                new Employee("Kabir", "Finance", 65000));
        Map<String, Integer> totals = staff.stream()
                .collect(Collectors.groupingBy(Employee::dept, TreeMap::new,
                        Collectors.summingInt(Employee::salary)));
        System.out.println("P2: " + totals);

        // P3
        String sql = """
                SELECT name, marks
                FROM %s
                WHERE marks > %d
                ORDER BY marks DESC;
                """.formatted("students", 60);
        System.out.print("P3:\n" + sql);

        // P4
        System.out.println("P4: " + describe(divide(10, 2)) + " | " + describe(divide(1, 0)));

        // P5
        var words = List.of("java", "is", "fun", "and", "powerful");
        var result = words.stream()
                .filter(w -> w.length() > 3)
                .map(String::toUpperCase)
                .toList();
        System.out.println("P5: " + result);
    }
}