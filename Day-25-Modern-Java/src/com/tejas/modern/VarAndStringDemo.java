package com.tejas.modern;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class VarAndStringDemo {

    static String typeOf(Object o) {
        return o.getClass().getSimpleName();
    }

    public static void main(String[] args) {
        var count = 10;                        // int
        var price = 99.5;                      // double
        var name = "Tejas";                    // String
        var names = new ArrayList<String>();   // ArrayList<String>
        names.add("Aarav");
        names.add("Diya");
        System.out.println("1. var types: " + typeOf(count) + ", " + typeOf(price)
                + ", " + typeOf(name) + ", " + typeOf(names));
        for (var n : names) {
            System.out.println("   hello " + n);
        }
        // var x;            // ERROR: initializer nahi hai
        // var y = null;     // ERROR: type infer nahi ho sakta
        // var z = {1, 2};   // ERROR: array initializer ko explicit type chahiye

        String blank = "   ";
        System.out.println("2. isBlank(3 spaces) : " + blank.isBlank()
                + " (isEmpty: " + blank.isEmpty() + ")");
        System.out.println("   strip() : [" + "  hi  ".strip() + "]");
        System.out.println("   repeat(3) : " + "ab".repeat(3));
        "line1\nline2\nline3".lines()
                .forEach(l -> System.out.println("   lines(): " + l));

        List<Integer> nums = List.of(5, 3, 8, 1);
        Map<String, Integer> ages = Map.of("Aarav", 20);
        System.out.println("3. List.of: " + nums + ", Map.of: " + ages);
        try {
            nums.add(9);
        } catch (UnsupportedOperationException ex) {
            System.out.println("   List.of is immutable -> UnsupportedOperationException");
        }

        var evens = nums.stream().filter(x -> x % 2 == 0).toList();
        System.out.println("4. Stream.toList(): " + evens);
        Optional<String> none = Optional.empty();
        System.out.println("   Optional.isEmpty(): " + none.isEmpty());
        none.ifPresentOrElse(
                v -> System.out.println("   value found"),
                () -> System.out.println("   ifPresentOrElse: nothing there"));
    }
}