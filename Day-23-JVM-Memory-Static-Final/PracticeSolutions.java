import java.util.*;

public class PracticeSolutions {

    // P2
    static class Ticket {
        private static int nextNo = 1;      // shared counter
        private final int no;

        Ticket() {
            this.no = nextNo++;
        }

        int getNo() { return no; }
    }

    // P3
    static class Config {
        private static final Config INSTANCE = new Config();

        private Config() { }

        static Config getInstance() { return INSTANCE; }
    }

    // P4
    static final class MathUtil {
        private MathUtil() { }              // object banana hi nahi hai

        static boolean isPrime(int n) {
            if (n < 2) return false;
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) return false;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        // P1
        String a = "hi";
        String b = "hi";
        String c = new String("hi");
        String d = c.intern();
        System.out.println("P1: a==b " + (a == b) + ", a==c " + (a == c) + ", a==d " + (a == d));

        // P2
        List<Integer> ids = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            ids.add(new Ticket().getNo());
        }
        System.out.println("P2: " + ids);

        // P3
        System.out.println("P3: " + (Config.getInstance() == Config.getInstance()));

        // P4
        List<Integer> primes = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            if (MathUtil.isPrime(i)) primes.add(i);
        }
        System.out.println("P4: " + primes);

        // P5
        final int[] arr = {1, 2, 3};
        arr[0] = 99;     // allowed. 'arr = new int[2];' compile error hota
        System.out.println("P5: " + Arrays.toString(arr));
    }
}
