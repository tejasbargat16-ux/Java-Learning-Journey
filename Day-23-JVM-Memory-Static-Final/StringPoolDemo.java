public class StringPoolDemo {
    public static void main(String[] args) {
        String a = "java";
        String b = "java";
        String c = new String("java");
        String d = c.intern();

        System.out.println("1. a == b : " + (a == b));
        System.out.println("   a == c : " + (a == c));
        System.out.println("   a.equals(c) : " + a.equals(c));
        System.out.println("   a == c.intern() : " + (a == d));

        String x = "ja" + "va";          // compile-time constant -> pooled
        String part = "ja";
        String y = part + "va";          // runtime concat -> new heap object
        final String fpart = "ja";
        String z = fpart + "va";         // final constant -> folded at compile time
        System.out.println("2. a == (\"ja\" + \"va\") : " + (a == x));
        System.out.println("   a == (part + \"va\") : " + (a == y));
        System.out.println("   a == y.intern() : " + (a == y.intern()));
        System.out.println("   a == (finalPart + \"va\") : " + (a == z));

        String s1 = "Hello";
        String s2 = s1;
        s1 = s1 + " World";   // naya String bana, s2 purane ko hi dikhata hai
        System.out.println("3. s1 = " + s1 + ", s2 = " + s2);

        String slow = "";
        for (int i = 0; i < 1000; i++) {
            slow += "x";                 // har baar naya String object
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("x");              // ek hi mutable buffer
        }
        System.out.println("4. same result: " + slow.equals(sb.toString())
                + ", length=" + slow.length());
    }
}
