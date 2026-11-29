import java.util.*;

public class ImmutableDemo {
    public static void main(String[] args) {
        String s = "Java";
        String t = s.concat(" 8");
        System.out.println("1. s = " + s + ", t = " + t);
        s.toUpperCase();   // result ignore kiya
        System.out.println("   after s.toUpperCase() (result ignored): " + s);

        List<String> source = new ArrayList<>(Arrays.asList("OOP", "Collections"));
        Course c1 = new Course("Java", source);
        source.add("Streams");   // bahar se change
        System.out.println("2. c1 after changing source list: " + c1);

        try {
            c1.getTopics().add("Hack");
        } catch (UnsupportedOperationException ex) {
            System.out.println("3. getTopics().add -> UnsupportedOperationException");
        }

        Course c2 = c1.withTopic("Streams");
        System.out.println("4. c1 (unchanged): " + c1);
        System.out.println("   c2 (new object): " + c2);
        System.out.println("   c1 == c2: " + (c1 == c2));

        StringBuilder sb = new StringBuilder("Java");
        sb.append(" 8");
        System.out.println("5. StringBuilder is mutable: " + sb);

        final List<String> finalList = new ArrayList<>();
        finalList.add("still changeable");
        System.out.println("6. final reference, mutable object: " + finalList);
    }
}
