import java.util.Scanner;

public class TemporarylessSwap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input numbers
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        // performing the swap
        num1 = num1 ^ num2;
        num2 = num1 ^ num2;
        num1 = num1 ^ num2;

        // display the output
        System.out.println("a = " + num1);
        System.out.println("b = " + num2);
    }
}
