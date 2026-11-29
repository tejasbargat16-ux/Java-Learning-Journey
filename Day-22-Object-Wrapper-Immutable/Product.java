import java.util.Objects;

public final class Product {
    private final String sku;
    private final String name;
    private final int price;

    public Product(String sku, String name, int price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public int getPrice() { return price; }

    // Immutable: "change" returns a new object
    public Product withPrice(int newPrice) {
        return new Product(sku, name, newPrice);
    }

    // Identity is the SKU (business key)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return sku.equals(((Product) o).sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public String toString() {
        return name + " (" + sku + ") Rs." + price;
    }
}
