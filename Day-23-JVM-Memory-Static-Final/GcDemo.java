import java.lang.ref.WeakReference;

public class GcDemo {

    static class Node {
        String name;
        Node next;
        Node(String name) { this.name = name; }
    }

    // GC ko kuch baar request karo, phir check karo object gaya ya nahi
    static boolean collected(WeakReference<?> ref) {
        for (int i = 0; i < 10 && ref.get() != null; i++) {
            System.gc();
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return ref.get() == null;
    }

    public static void main(String[] args) {
        // 1. Strong reference zinda hai -> object bachega
        Object strong = new Object();
        WeakReference<Object> r1 = new WeakReference<>(strong);
        System.gc();
        System.out.println("1. Strong ref alive, object survives: " + (r1.get() == strong));

        // 2. Reference null kiya -> eligible
        strong = null;
        System.out.println("2. After strong = null, collected: " + collected(r1));

        // 3. Island of isolation (cycle)
        Node a = new Node("A");
        Node b = new Node("B");
        a.next = b;
        b.next = a;
        WeakReference<Node> ra = new WeakReference<>(a);
        a = null;
        b = null;
        System.out.println("3. Circular objects collected: " + collected(ra));

        // 4. Reference reassign kiya
        String s = new String("temp");
        WeakReference<String> rs = new WeakReference<>(s);
        s = new String("other");
        System.out.println("4. Old object after reassign collected: " + collected(rs));
    }
}
