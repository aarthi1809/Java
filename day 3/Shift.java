import java.util.Scanner;

public class Shift {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.print("Enter shift position: ");
        int pos = sc.nextInt();

        System.out.println("Left Shift = " + (n << pos));
        System.out.println("Right Shift = " + (n >> pos));

        sc.close();
    }
}