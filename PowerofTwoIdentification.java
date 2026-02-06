import java.util.Scanner;

public class PowerofTwoIdentification {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input number
        int num = sc.nextInt();

        // checking condition and display output
        if (num > 0 && (num & (num - 1)) == 0)
            System.out.println("true");
        else
            System.out.println("false");
    }
}

