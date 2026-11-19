/**
 * Enum implementing an interface.
 *
 * Every constant supplies its own lambda for the single abstract method,
 * making the enum a type-safe alternative to a switch-based calculator.
 */
import java.util.function.DoubleBinaryOperator;

public enum Operation {
    ADD("+", (a, b) -> a + b),
    SUBTRACT("-", (a, b) -> a - b),
    MULTIPLY("*", (a, b) -> a * b),
    DIVIDE("/", (a, b) -> {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    });

    private final String symbol;
    private final DoubleBinaryOperator op;

    Operation(String symbol, DoubleBinaryOperator op) {
        this.symbol = symbol;
        this.op = op;
    }

    public String getSymbol() {
        return symbol;
    }

    public double apply(double a, double b) {
        return op.applyAsDouble(a, b);
    }

    // Lookup by symbol string (e.g. from user input)
    public static Operation valueOfSymbol(String sym) {
        for (Operation op : values()) {
            if (op.symbol.equalsIgnoreCase(sym)) {
                return op;
            }
        }
        throw new IllegalArgumentException("Unknown operator symbol: " + sym);
    }

    @Override
    public String toString() {
        return symbol;
    }
}
