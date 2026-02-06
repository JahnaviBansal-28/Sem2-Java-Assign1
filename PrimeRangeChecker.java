import java.util.Scanner;

public class PrimeRangeChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input the two numbers
        System.out.print("Enter start number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter end number: ");
        int num2 = sc.nextInt();

        // to display prime numbers between the given numbers
        for (int n = num1; n <= num2; n++) {

            int count = 0;   // counts divisors

            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    count++;
                }
            }

            if (count == 2) {   // only 1 and itself
                System.out.print(n + " ");
            }
        }
    }
}
