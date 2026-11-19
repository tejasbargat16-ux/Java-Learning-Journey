import java.util.Scanner;

/**
 * Advanced enum patterns: fields, constructor, abstract method per constant,
 * interfaces, switch expressions, EnumSet, EnumMap.
 */
public class EnumAdvanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Enum with fields & methods ---");
        for (Size s : Size.values()) {
            System.out.printf("%-8s Rs.%-4d tax-incl Rs.%-4d %s%n",
                    s, s.getPrice(), s.getPriceWithTax(), s.getOunces());
        }

        System.out.println("\n--- DrinkType constant-specific bodies ---");
        for (DrinkType d : DrinkType.values()) {
            System.out.printf("%-14s -> %s [caffeinated=%b]%n",
                    d.formattedName(), d.prepare(), d.isCaffeinated());
        }

        System.out.println("\n--- Operation enum (interface + lambdas) ---");
        System.out.print("Enter an operator (+, -, *, /): ");
        String input = sc.next();
        try {
            Operation op = Operation.valueOfSymbol(input);
            double result = op.apply(10, 5);
            System.out.printf("10 %s 5 = %.2f%n", op.getSymbol(), result);
        } catch (IllegalArgumentException e) {
            System.out.println("Unknown operator: " + input);
        }

        System.out.println("\n--- OrderStatus state machine ---");
        OrderStatus st = OrderStatus.PLACED;
        OrderStatus[] path = { OrderStatus.PREPARING, OrderStatus.READY,
                OrderStatus.DELIVERED };
        for (OrderStatus next : path) {
            System.out.print(st + " -> " + next + ": ");
            if (st.canTransitionTo(next)) {
                st = next;
                System.out.println("OK");
            } else {
                System.out.println("REJECTED");
            }
        }
        System.out.println("Final status: " + st + " (terminal=" + st.isTerminal() + ")");

        System.out.println("\n--- EnumSet / EnumMap ---");
        java.util.EnumSet<Size> mediumAndUp = java.util.EnumSet.range(Size.MEDIUM, Size.LARGE);
        System.out.println("Medium+ sizes: " + mediumAndUp);

        java.util.EnumMap<Size, String> sizesByName = new java.util.EnumMap<>(Size.class);
        for (Size s : Size.values()) {
            sizesByName.put(s, s.toString());
        }
        System.out.println("Sizes map: " + sizesByName);

        sc.close();
    }
}