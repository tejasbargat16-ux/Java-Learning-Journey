public class MemoryDemo {

    static class Box {
        int value;
        Box(int value) { this.value = value; }
    }

    static void changePrimitive(int n) { n = 99; }
    static void changeObject(Box b)    { b.value = 99; }
    static void reassign(Box b)        { b = new Box(555); }

    static int depth = 0;
    static void recurse() {
        depth++;
        recurse();      // koi base case nahi
    }

    public static void main(String[] args) {
        int n = 10;
        changePrimitive(n);
        System.out.println("1. primitive after method: " + n);

        Box box = new Box(10);
        changeObject(box);
        System.out.println("2. object field after changeObject: " + box.value);
        reassign(box);
        System.out.println("3. after reassign(box): " + box.value);

        int[] arr = new int[3];       // 'arr' reference stack par, array object heap mein
        int[] alias = arr;
        alias[0] = 7;
        System.out.println("4. arr[0] via alias: " + arr[0]
                + ", same object: " + (arr == alias));

        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("5. Caught StackOverflowError, depth > 1000: " + (depth > 1000));
        }

        Runtime rt = Runtime.getRuntime();
        System.out.println("6. maxMemory > 0: " + (rt.maxMemory() > 0)
                + ", totalMemory >= freeMemory: " + (rt.totalMemory() >= rt.freeMemory()));
    }
}
