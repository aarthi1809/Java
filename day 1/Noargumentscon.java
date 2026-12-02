import java.util.Scanner;

public class Noargumentscon {
    int x;
    int n;

    
    Noargumentscon() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x: ");
        x = sc.nextInt();
        System.out.print("Enter n: ");
        n = sc.nextInt();
    }

    void print() {
        long result = 1;
        System.out.println("Series:");
        for (int i = 1; i <= n; i++) {
            result = result * x;      
            System.out.println(x + "^" + i + " = " + result);
        }
    }

    public static void main(String[] args) {
        Noargumentscon obj = new Noargumentscon();   
        obj.print();
    }
}