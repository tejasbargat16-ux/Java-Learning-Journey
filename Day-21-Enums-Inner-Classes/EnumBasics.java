import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EnumBasics {
    public static void main(String[] args) {
        Priority p = Priority.HIGH;
        System.out.println("1. p = " + p);
        System.out.println("2. name() = " + p.name() + ", ordinal() = " + p.ordinal());

        System.out.println("3. values(): " + Arrays.toString(Priority.values()));
        for (Priority x : Priority.values()) {
            System.out.println("   " + x.ordinal() + " -> " + x);
        }

        Priority q = Priority.valueOf("LOW");
        System.out.println("4. valueOf(\"LOW\") = " + q);

        try {
            Priority.valueOf("URGENT");
        } catch (IllegalArgumentException ex) {
            System.out.println("5. Error: " + ex.getMessage());
        }

        System.out.println("6. LOW.compareTo(CRITICAL): "
                + Priority.LOW.compareTo(Priority.CRITICAL));
        System.out.println("7. == check: " + (Priority.valueOf("HIGH") == Priority.HIGH));

        switch (p) {
            case LOW:
            case MEDIUM:
                System.out.println("8. Can wait");
                break;
            case HIGH:
            case CRITICAL:
                System.out.println("8. Handle now");
                break;
        }

        Priority[] arr = { Priority.HIGH, Priority.LOW, Priority.CRITICAL, Priority.MEDIUM };
        Arrays.sort(arr);
        System.out.println("9. Sorted: " + Arrays.toString(arr));

        List<Priority> urgent = Arrays.stream(Priority.values())
                .filter(x -> x.ordinal() >= 2)
                .collect(Collectors.toList());
        System.out.println("10. Stream filter (ordinal >= 2): " + urgent);
    }
}
