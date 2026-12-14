import java.util.ArrayList;
import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        int[] a = {3, 1, 2};                      // array
        Arrays.sort(a);                           // Arrays class
        System.out.println(Arrays.toString(a));   // [1, 2, 3]

        ArrayList<Integer> list = new ArrayList<>();  // ArrayList class
        list.add(10);
        list.add(20);
        list.remove(0);                         // removes item at index 0
        System.out.println(list);               // [20]
    }
}