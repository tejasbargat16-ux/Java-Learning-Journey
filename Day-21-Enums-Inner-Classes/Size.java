/**
 * Enum with fields, a constructor, and accessor methods.
 *
 * Each constant passes its own arguments to the constructor:
 *   SMALL(250), MEDIUM(350), LARGE(450)
 */
public enum Size {
    SMALL(250, "8 oz"),
    MEDIUM(350, "12 oz"),
    LARGE(450, "16 oz");

    private final int price;
    private final String ounces;

    Size(int price, String ounces) {
        this.price = price;
        this.ounces = ounces;
    }

    public int getPrice() {
        return price;
    }

    public String getOunces() {
        return ounces;
    }

    public int getPriceWithTax() {
        return (int) Math.round(price * 1.05); // 5% tax
    }

    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase()
                + " (" + ounces + ", Rs." + price + ")";
    }
}
