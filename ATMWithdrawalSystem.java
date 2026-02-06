import java.util.Scanner;

public class ATMWithdrawalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input balance
        System.out.print("Enter balance: ");
        double balance = sc.nextDouble();

        // input withdrawal amount
        System.out.print("Enter withdrawal amount: ");
        double amt = sc.nextDouble();

        // checking conditions and display message
        if (amt % 100 == 0 && balance - amt >= 1000) {
            balance -= amt;
            System.out.println("Withdrawal Successful");
        }
        else {
            System.out.println("Withdrawal Failed");
        }
    }
}
