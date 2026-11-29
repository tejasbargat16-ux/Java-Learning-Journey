import java.util.*;
import java.util.stream.Collectors;

public class PracticeSolutions {

    // P1
    static class Point {
        private final int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point)) return false;
            Point p = (Point) o;
            return x == p.x && y == p.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "(" + x + "," + y + ")";
        }
    }

    // P2
    static int sumDigits(String text) {
        int sum = 0;
        for (char ch : text.toCharArray()) {
            if (Character.isDigit(ch)) {
                sum += Character.getNumericValue(ch);
            }
        }
        return sum;
    }

    // P3
    static Optional<Integer> tryParse(String s) {
        try {
            return Optional.of(Integer.parseInt(s.trim()));
        } catch (NumberFormatException ex) {
            return Optional.empty();
        }
    }

    // P4
    static final class Money {
        private final long amount;
        private final String currency;

        Money(long amount, String currency) {
            this.amount = amount;
            this.currency = currency;
        }

        Money add(Money other) {
            if (!currency.equals(other.currency)) {
                throw new IllegalArgumentException("Currency mismatch");
            }
            return new Money(amount + other.amount, currency);
        }

        @Override
        public String toString() {
            return currency + " " + amount;
        }
    }

    public static void main(String[] args) {
        // P1
        Set<Point> pts = new HashSet<>();
        pts.add(new Point(1, 2));
        pts.add(new Point(3, 4));
        pts.add(new Point(1, 2));
        System.out.println("P1: size=" + pts.size()
                + ", contains (3,4)=" + pts.contains(new Point(3, 4)));

        // P2
        System.out.println("P2: " + sumDigits("a1b2c3"));

        // P3
        List<Integer> nums = Arrays.asList("5", "abc", "12", "7.5", "-3").stream()
                .map(PracticeSolutions::tryParse)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
        int total = nums.stream().mapToInt(Integer::intValue).sum();
        System.out.println("P3: " + nums + ", sum=" + total);

        // P4
        Money m1 = new Money(100, "INR");
        Money m2 = new Money(50, "INR");
        Money m3 = m1.add(m2);
        System.out.println("P4: " + m3 + " (original still " + m1 + ")");

        // P5
        Integer a = 1000, b = 1000;
        System.out.println("P5: a==b " + (a == b)
                + ", a.equals(b) " + a.equals(b)
                + ", Objects.equals(null,null) " + Objects.equals(null, null)
                + ", Objects.equals(5,null) " + Objects.equals(5, null));
    }
}
