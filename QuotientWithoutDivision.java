import java.util.Scanner;

public class QuotientWithoutDivision {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input numbers
        int dividend = sc.nextInt();
        int divisor = sc.nextInt();

        // performing operations
        int quotient = 0;

        while (dividend >= divisor) {
            dividend = dividend - divisor;
            quotient++;
        }

        // displaying output
        System.out.println("Quotient = " + quotient);
    }
}
