import java.util.Arrays;

public class Sheet6 {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
            {"Abinaya", 90, 85.5, new Object[]{10, 20}},
            {"Krithish", 80, 92.5, new Object[]{30, 40}}
        };

        Object[][] b = {
            {"Abinaya", 90, 85.5, new Object[]{10, 20}},
            {"Krithish", 80, 92.5, new Object[]{30, 40}}
        };

        System.out.println("Sheets Equal: " + areSheetsEqual(a, b));

        System.out.println("Digest of A: " + sheetDigest(a));

        System.out.println("Digest of B: " + sheetDigest(b));

        System.out.println("Digests Equal: " +
            (sheetDigest(a) == sheetDigest(b)));
    }
}