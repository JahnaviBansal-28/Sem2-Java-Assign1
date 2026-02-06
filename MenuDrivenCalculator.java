import java.util.Scanner;
public class MenuDrivenCalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input numbers
        System.out.print("Enter two numbers: ");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();

        // select option
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("5.Modulus");

        // input choice
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.println("Result = " + (num1 + num2));
                break;
            case 2:
                System.out.println("Result = " + (num1 - num2));
                break;
            case 3:
                System.out.println("Result = " + (num1 * num2));
                break;
            case 4:
                System.out.println("Result = " + (num1 / num2));
                break;
            case 5:
                System.out.println("Result = " + (num1 % num2));
                break;
            default:
                System.out.println("Invalid Choice");


        }
    }
}
