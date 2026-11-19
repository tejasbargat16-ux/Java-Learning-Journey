import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Scanner;

public class CoffeeShopApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== ENUM DEMO: Coffee Shop ===");
        System.out.println("--- Size with price + tax ---");
        for (Size s : Size.values()) {
            System.out.printf("%-6s %-5s Rs.%-4d +5%% tax = Rs.%d%n",
                    s.name(), s.getOunces(), s.getPrice(), s.getPriceWithTax());
        }

        System.out.println("\n--- DrinkType with prepare() ---");
        for (DrinkType d : DrinkType.values()) {
            System.out.printf("%-14s caffeinated=%-5b -> %s%n",
                    d.formattedName(), d.isCaffeinated(), d.prepare());
        }

        System.out.println("\n--- Operation enum (constant-specific bodies) ---");
        for (Operation op : Operation.values()) {
            System.out.printf("10 %s 3 = %.2f%n", op.getSymbol(), op.apply(10, 3));
        }

        System.out.println("\n--- OrderStatus transitions ---");
        for (OrderStatus st : OrderStatus.values()) {
            System.out.printf("%-10s terminal=%-5b can->DELIVERED=%b%n",
                    st, st.isTerminal(), st.canTransitionTo(OrderStatus.DELIVERED));
        }

        System.out.println("\n--- EnumSet / EnumMap ---");
        Order order = new Order(101, "Asha",
                java.util.Arrays.asList(DrinkType.ESPRESSO, DrinkType.LATTE));
        System.out.println(order);
        System.out.println("All drink types known to system: "
                + EnumSet.allOf(DrinkType.class));
        System.out.println("Map of drink -> recipe:\n" + order.menuByStatus());
    }
}