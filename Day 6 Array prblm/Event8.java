import java.util.Arrays;

public class Event8 {

    public static Event8[] growQueue(Event8[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event8[] current = new Event8[3];

        current[0] = new Event8();
        current[1] = new Event8();
        current[2] = new Event8();

        Event8[] result = growQueue(current, 6);

        System.out.println("New Capacity: " + result.length);

        System.out.println("Index 0: " + result[0]);
        System.out.println("Index 1: " + result[1]);
        System.out.println("Index 2: " + result[2]);
        System.out.println("Index 3: " + result[3]);
        System.out.println("Index 4: " + result[4]);
        System.out.println("Index 5: " + result[5]);
    }
}