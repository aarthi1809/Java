import java.util.Arrays;

public class Byte7 {

    public static int compareUnsignedHeaders(byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        assert compareUnsignedHeaders(a, b) > 0;
        assert compareUnsignedHeaders(a, c) > 0;

        System.out.println("200 is greater than 50: " +
            (compareUnsignedHeaders(a, b) > 0));

        System.out.println("200 is greater than 127: " +
            (compareUnsignedHeaders(a, c) > 0));

        System.out.println("All assertions passed!");
    }
}