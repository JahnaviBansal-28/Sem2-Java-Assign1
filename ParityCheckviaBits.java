import java.util.Scanner;

public class ParityCheckviaBits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input number
        int num = sc.nextInt();

        // checking condition and display output
        if ((num & 1) == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}
