import java.util.*;

public class WrapperDemo {
    public static void main(String[] args) {
        int a = 10;
        Integer boxed = a;      // autoboxing
        int back = boxed;       // unboxing
        System.out.println("1. boxed=" + boxed + ", back=" + back);

        int n = Integer.parseInt("123");
        Integer m = Integer.valueOf("456");
        double d = Double.parseDouble("3.5");
        boolean flag = Boolean.parseBoolean("TRUE");
        System.out.println("2. parseInt=" + n + ", valueOf=" + m
                + ", parseDouble=" + d + ", parseBoolean=" + flag);

        try {
            Integer.parseInt("12a");
        } catch (NumberFormatException ex) {
            System.out.println("3. Error: " + ex.getMessage());
        }

        System.out.println("4. Integer.MAX_VALUE=" + Integer.MAX_VALUE
                + ", MIN_VALUE=" + Integer.MIN_VALUE);
        System.out.println("   Max + 1 (overflow) = " + (Integer.MAX_VALUE + 1));
        System.out.println("   toBinaryString(10)=" + Integer.toBinaryString(10)
                + ", toHexString(255)=" + Integer.toHexString(255));
        System.out.println("   Integer.compare(5, 9)=" + Integer.compare(5, 9));
        System.out.println("   Character.isDigit('7')=" + Character.isDigit('7')
                + ", Character.isLetter('7')=" + Character.isLetter('7'));

        Integer i1 = 127, i2 = 127;
        Integer i3 = 128, i4 = 128;
        System.out.println("5. 127 == 127 : " + (i1 == i2));
        System.out.println("   128 == 128 : " + (i3 == i4));
        System.out.println("   128 equals : " + i3.equals(i4));

        Integer missing = null;
        try {
            int z = missing;    // unboxing null
        } catch (NullPointerException ex) {
            System.out.println("6. Unboxing null -> NullPointerException");
        }
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Aarav", 90);
        System.out.println("   getOrDefault: " + marks.getOrDefault("Diya", 0));

        Integer one = 1;
        Long oneL = 1L;
        System.out.println("7. Integer(1).equals(Long(1)): " + one.equals(oneL));

        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        list.remove(1);                        // remove by INDEX
        System.out.println("8. remove(1) : " + list);
        list.remove(Integer.valueOf(40));      // remove by VALUE
        System.out.println("   remove(Integer 40) : " + list);

        List<String> raw = Arrays.asList("10", "20", "x", "40");
        int sum = 0;
        for (String s : raw) {
            try {
                sum += Integer.parseInt(s);
            } catch (NumberFormatException ex) {
                System.out.println("   Skipping: " + s);
            }
        }
        System.out.println("9. Sum of valid numbers: " + sum);
    }
}
