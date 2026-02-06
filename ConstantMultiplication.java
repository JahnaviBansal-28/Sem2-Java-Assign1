import java.util.Scanner;

public class  ConstantMultiplication{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input number
        int n = sc.nextInt();

        // performing operation
        int result = (n << 3) - n;   // 8n - n

        // display output
        System.out.println("Result = " + result);
    }
}
