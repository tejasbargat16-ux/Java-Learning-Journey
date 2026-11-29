import java.util.*;

public class ShopApp {
    private static final Map<String, Product> catalog = new LinkedHashMap<>();

    private static void loadCatalog(List<String> lines) {
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length != 3) {
                System.out.println("Skipped (bad format): " + line);
                continue;
            }
            try {
                int price = Integer.parseInt(parts[2].trim());
                Product p = new Product(parts[0].trim(), parts[1].trim(), price);
                catalog.put(p.getSku(), p);
            } catch (NumberFormatException ex) {          // subclass pehle
                System.out.println("Skipped (bad price): " + line);
            } catch (IllegalArgumentException ex) {       // superclass baad mein
                System.out.println("Skipped (" + ex.getMessage() + "): " + line);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("===== SHOP: PRODUCT CATALOG & CART =====");

        System.out.println("\n--- Loading Catalog ---");
        loadCatalog(Arrays.asList(
                "P1,Notebook,50",
                "P2,Pen,10",
                "P3,Bag,abc",
                "P4,Bottle",
                "P5,Cable,-20",
                "P6,Earphones,299"));
        System.out.println("Catalog loaded: " + catalog.size() + " products");

        System.out.println("\n--- Catalog ---");
        catalog.values().forEach(p -> System.out.println("  " + p));

        System.out.println("\n--- Placing Orders ---");
        Cart cart = new Cart();
        List<String> orders = Arrays.asList("P1:2", "P2:5", "P9:1", "P1:1", "P6:x", "P6:1");
        for (String o : orders) {
            String[] kv = o.split(":");
            Product p = catalog.get(kv[0]);
            if (p == null) {
                System.out.println("Unknown SKU: " + kv[0]);
                continue;
            }
            try {
                cart.add(p, Integer.parseInt(kv[1]));
            } catch (NumberFormatException ex) {
                System.out.println("Bad quantity for " + kv[0] + ": " + kv[1]);
            }
        }

        System.out.println("\n--- Cart ---");
        cart.print();
        System.out.println("Total quantity: " + cart.itemCount());

        System.out.println("\n--- Equal Product merges (equals + hashCode) ---");
        cart.add(new Product("P1", "Notebook", 50), 2);   // naya object, same SKU
        cart.print();
        System.out.println("Distinct products in cart: " + cart.view().size());
        try {
            cart.view().put(catalog.get("P2"), 1);
        } catch (UnsupportedOperationException ex) {
            System.out.println("cart.view() is read-only: UnsupportedOperationException");
        }

        System.out.println("\n--- Immutability ---");
        Product pen = catalog.get("P2");
        Product cheaper = pen.withPrice(8);
        System.out.println("Original  : " + pen);
        System.out.println("Discounted: " + cheaper);
        System.out.println("Same object? " + (pen == cheaper));
        System.out.println("Same product (equals)? " + pen.equals(cheaper));
    }
}
