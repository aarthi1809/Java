import java.util.Arrays;

public class ArrayDemo {
    public static void main(String[] args) {
        int[] marks = {85, 72, 90, 66};
        String[] names = {"Anu", "Aarthi", "Madhu"};

        Arrays.sort(marks);

        System.out.println(Arrays.toString(marks));   // [66, 72, 85, 90]
        System.out.println(Arrays.toString(names));   // [Anu, Aarthi, Madhu]
        System.out.println(marks.length);             // 4
    }
}