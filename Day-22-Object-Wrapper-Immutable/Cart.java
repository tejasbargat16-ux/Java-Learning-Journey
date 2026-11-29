import java.util.*;

public class Cart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    public void add(Product p, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        items.merge(p, qty, Integer::sum);   // equals + hashCode decide "same product"
    }

    public int total() {
        int sum = 0;
        for (Map.Entry<Product, Integer> e : items.entrySet()) {
            sum += e.getKey().getPrice() * e.getValue();   // unboxing
        }
        return sum;
    }

    public int itemCount() {
        int count = 0;
        for (int q : items.values()) {   // unboxing in for-each
            count += q;
        }
        return count;
    }

    public Map<Product, Integer> view() {
        return Collections.unmodifiableMap(items);
    }

    public void print() {
        for (Map.Entry<Product, Integer> e : items.entrySet()) {
            Product p = e.getKey();
            int q = e.getValue();
            System.out.println("  " + p.getName() + " x" + q
                    + " = Rs." + (p.getPrice() * q));
        }
        System.out.println("  TOTAL = Rs." + total());
    }
}
