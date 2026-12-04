import java.util.Scanner;

public class Rotate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.print("Enter position: ");
        int r = sc.nextInt();

        System.out.println("Left Rotate = " + Integer.rotateLeft(n, r));

        System.out.println("Right Rotate = " + Integer.rotateRight(n, r));

        sc.close();
    }
}