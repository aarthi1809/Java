import java.util.Arrays;

public class TimeStamp9 {

    public static int findOrInsertionSlot(long[] timestamps,
                                          int fromIndex,
                                          int toIndex,
                                          long targetKey) {

        int result = Arrays.binarySearch(
            timestamps, fromIndex, toIndex, targetKey
        );

        if (result >= 0) {
            return result;
        } else {
            return -result - 1;
        }
    }

    public static void main(String[] args) {

        long[] timestamps = {100, 200, 300, 400, 500};

        int result1 = findOrInsertionSlot(timestamps, 0, 5, 300);
        System.out.println("Existing key index: " + result1);

        int result2 = findOrInsertionSlot(timestamps, 0, 5, 350);
        System.out.println("Insertion position: " + result2);
    }
}