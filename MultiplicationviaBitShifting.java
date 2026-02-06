import java.util.Scanner;

public class MultiplicationviaBitShifting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input numbers
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        // performing operation
        int result = 0;

        while (num2 != 0) {
            if ((num2 & 1) == 1)
                result = result + num1;

            num1 = num1 << 1;
            num2 = num2 >> 1;
        }

        // display output
        System.out.println("Product = " + result);
    }
}
