import java.util.*;

public class ObjectMethodsDemo {
    public static void main(String[] args) {
        PlainBook p1 = new PlainBook("Java", 500);
        PlainBook p2 = new PlainBook("Java", 500);

        System.out.println("1. Default toString starts with 'PlainBook@': "
                + p1.toString().startsWith("PlainBook@"));
        System.out.println("   (hash part after @ changes on every run -> nondeterministic)");
        System.out.println("2. p1 == p2      : " + (p1 == p2));
        System.out.println("   p1.equals(p2) : " + p1.equals(p2));
        System.out.println("   p1.equals(p1) : " + p1.equals(p1));

        Book b1 = new Book("111", "Java", 500);
        Book b2 = new Book("111", "Java", 500);
        Book b3 = new Book("222", "DSA", 300);
        System.out.println("3. toString: " + b1);
        System.out.println("4. b1 == b2       : " + (b1 == b2));
        System.out.println("   b1.equals(b2)  : " + b1.equals(b2));
        System.out.println("   b1.equals(b3)  : " + b1.equals(b3));
        System.out.println("   b1.equals(null): " + b1.equals(null));
        System.out.println("5. hashCode equal for equal objects: "
                + (b1.hashCode() == b2.hashCode()));

        Set<PlainBook> plainSet = new HashSet<>(Arrays.asList(p1, p2));
        Set<Book> bookSet = new HashSet<>(Arrays.asList(b1, b2));
        System.out.println("6. HashSet<PlainBook> size: " + plainSet.size());
        System.out.println("   HashSet<Book> size     : " + bookSet.size());

        Map<Book, String> shelf = new HashMap<>();
        shelf.put(b1, "Shelf A");
        System.out.println("7. Lookup with equal Book key: "
                + shelf.get(new Book("111", "Java", 500)));
        Map<PlainBook, String> plainShelf = new HashMap<>();
        plainShelf.put(p1, "Shelf A");
        System.out.println("   Lookup with equal PlainBook key: "
                + plainShelf.get(new PlainBook("Java", 500)));

        BrokenBook x = new BrokenBook("Java");
        BrokenBook y = new BrokenBook("Java");
        Set<BrokenBook> broken = new HashSet<>();
        broken.add(x);
        System.out.println("8. x.equals(y): " + x.equals(y));
        System.out.println("   HashSet contains(y): " + broken.contains(y)
                + "  (practically always false)");

        System.out.println("9. getClass().getSimpleName(): " + b1.getClass().getSimpleName());
        System.out.println("   b1 instanceof Object: " + (b1 instanceof Object));
    }
}
