import java.util.Scanner;

public class SumNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int sum = 0;

        System.out.println("Enter numbers:");

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
        }

        System.out.println("Sum = " + sum);

        sc.close();
    }
}