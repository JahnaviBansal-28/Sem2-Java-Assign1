import java.util.Scanner;

public class SubtractWithoutMinus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input numbers
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        // performing operation
        // a - b = a + (~b + 1)
        int negB = ~num2 + 1;

        while (negB != 0) {
            int carry = num1 & negB;
            num1 = num1 ^ negB;
            negB = carry << 1;
        }

        // display output
        System.out.println("Result = " + num1);
    }
}
