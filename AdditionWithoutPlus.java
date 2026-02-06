import java.util.Scanner;

public class AdditionWithoutPlus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input numbers
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        // performing operation
        while (num2 != 0) {
            int carry = num1 & num2;
            num1 = num1 ^ num2;
            num2 = carry << 1;
        }

        // display output
        System.out.println("Sum = " + num1);
    }
}
