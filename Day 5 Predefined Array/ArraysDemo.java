import java.util.Arrays;

public class ArraysDemo {
    public static void main(String[] args) {
        int[] a = {40, 10, 30, 20};

        Arrays.sort(a);
        System.out.println(Arrays.toString(a));        // [10, 20, 30, 40]

        System.out.println(Arrays.binarySearch(a, 30)); // 2

        int[] b = Arrays.copyOf(a, 4);
        System.out.println(Arrays.toString(b));        // [10, 20, 30, 40, 0, 0]

        int[] c = Arrays.copyOfRange(a, 1, 3);         // index 1 and 2
        System.out.println(Arrays.toString(c));        // [20, 30]

        System.out.println(Arrays.equals(a, b));       // false

        int[] d = new int[3];
        Arrays.fill(d, 7);
        System.out.println(Arrays.toString(d));        // [7, 7, 7]

        String[] s = {"C", "Java"};
        System.out.println(Arrays.asList(s));          // [C, Java]
    }
}