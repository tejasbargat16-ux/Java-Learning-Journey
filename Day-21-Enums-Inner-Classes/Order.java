import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;

public class Order {
    private final int orderId;
    private final String customer;
    private final List<DrinkType> items;
    private OrderStatus status;

    public Order(int orderId, String customer, List<DrinkType> items) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.status = OrderStatus.PLACED;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public List<DrinkType> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public boolean advance() {
        if (status.canTransitionTo(OrderStatus.PREPARING)) {
            status = OrderStatus.PREPARING;
            return true;
        } else if (status.canTransitionTo(OrderStatus.READY)) {
            status = OrderStatus.READY;
            return true;
        } else if (status.canTransitionTo(OrderStatus.DELIVERED)) {
            status = OrderStatus.DELIVERED;
            return true;
        }
        return false;
    }

    public boolean cancel() {
        if (status.canTransitionTo(OrderStatus.CANCELLED)) {
            status = OrderStatus.CANCELLED;
            return true;
        }
        return false;
    }

    public double total() {
        double total = 0;
        for (DrinkType d : items) {
            total += Size.MEDIUM.getPriceWithTax();
        }
        return total;
    }

    public String menuByStatus() {
        EnumSet<DrinkType> set = EnumSet.allOf(DrinkType.class);
        EnumMap<DrinkType, String> m = new EnumMap<>(DrinkType.class);
        for (DrinkType d : set) {
            m.put(d, d.prepare());
        }
        return m.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order #").append(orderId)
          .append(" for ").append(customer)
          .append(" [").append(status).append("]\n");
        for (DrinkType d : items) {
            sb.append("  - ").append(d.formattedName()).append(" : ").append(d.prepare()).append("\n");
        }
        sb.append("  Total: ").append(total());
        return sb.toString();
    }
}