import java.util.Scanner;

public class MaximumWithoutComparison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input numbers
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        // checking maximum
        int diff = num1 - num2;
        int k = (diff >> 31) & 1;

        int max = num1 - k * diff;

        // displaying output
        System.out.println("Max = " + max);
    }
}
