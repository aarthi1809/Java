import java.util.Scanner;

public class ThirdSmallest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (arr[i] < first) {
                third = second;
                second = first;
                first = arr[i];
            }
            else if (arr[i] < second && arr[i] != first) {
                third = second;
                second = arr[i];
            }
            else if (arr[i] < third && arr[i] != second && arr[i] != first) {
                third = arr[i];
            }
        }

        if (third == Integer.MAX_VALUE)
            System.out.println("Third smallest not found");
        else
            System.out.println("Third Smallest = " + third);

        sc.close();
    }
}