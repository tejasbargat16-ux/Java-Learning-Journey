import java.util.*;
import java.util.stream.Collectors;

public class PracticeSolutions {
    public static void main(String[] args) {
        // Problem 1: Enum with fields — category-wise drink pricing
        System.out.println("--- P1: Drink category pricing ---");
        for (DrinkType d : DrinkType.values()) {
            System.out.printf("%-14s -> %s%n", d.formattedName(), d.prepare());
        }

        // Problem 2: Size price with tax (stream + enum)
        System.out.println("\n--- P2: Size prices with 5% tax (stream) ---");
        Arrays.stream(Size.values())
                .map(s -> s + " -> Rs." + s.getPriceWithTax())
                .forEach(System.out::println);

        // Problem 3: Operation calculator via enum
        System.out.println("\n--- P3: Operation enum calculator ---");
        double[][] ops = { { 10, 5 }, { 20, 4 }, { 100, 0 } };
        for (double[] p : ops) {
            try {
                System.out.printf("%.0f + %.0f = %.0f%n", p[0], p[1],
                        Operation.ADD.apply(p[0], p[1]));
                System.out.printf("%.0f / %.0f = %.2f%n", p[0], p[1],
                        Operation.DIVIDE.apply(p[0], p[1]));
            } catch (ArithmeticException e) {
                System.out.println("Division by zero: " + e.getMessage());
            }
        }

        // Problem 4: Order status transitions
        System.out.println("\n--- P4: Order status transition validation ---");
        OrderStatus[] seq = { OrderStatus.PLACED, OrderStatus.PREPARING,
                OrderStatus.READY, OrderStatus.DELIVERED, OrderStatus.CANCELLED };
        OrderStatus cur = OrderStatus.PLACED;
        for (OrderStatus next : seq) {
            boolean ok = cur.canTransitionTo(next);
            System.out.printf("%-10s -> %-10s %s%n", cur, next,
                    ok ? "ALLOWED" : "BLOCKED");
            if (ok) cur = next;
        }

        // Problem 5: EnumSet / EnumMap usage
        System.out.println("\n--- P5: EnumSet & EnumMap ---");
        EnumSet<Size> allSizes = EnumSet.allOf(Size.class);
        EnumSet<Size> smallAndMedium = EnumSet.of(Size.SMALL, Size.MEDIUM);
        EnumMap<Size, Integer> stock = new EnumMap<>(Size.class);
        stock.put(Size.SMALL, 10);
        stock.put(Size.MEDIUM, 25);
        stock.put(Size.LARGE, 40);
        System.out.println("All sizes:   " + allSizes);
        System.out.println("Small+Med:   " + smallAndMedium);
        System.out.println("Stock map:   " + stock);
    }
}