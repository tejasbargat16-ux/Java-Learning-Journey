/**
 * Enum as a state machine for an order's lifecycle.
 *
 * PLACED -> PREPARING -> READY -> DELIVERED
 *          \-> CANCELLED (allowed from PLACED or PREPARING)
 */
public enum OrderStatus {
    PLACED, PREPARING, READY, DELIVERED, CANCELLED;

    public boolean canTransitionTo(OrderStatus next) {
        switch (this) {
            case PLACED:
                return next == PREPARING || next == CANCELLED;
            case PREPARING:
                return next == READY || next == CANCELLED;
            case READY:
                return next == DELIVERED;
            case DELIVERED:
            case CANCELLED:
            default:
                return false;
        }
    }

    public boolean isTerminal() {
        return this == DELIVERED || this == CANCELLED;
    }
}
