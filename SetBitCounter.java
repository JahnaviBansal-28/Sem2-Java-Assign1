import java.util.Scanner;

public class SetBitCounter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input number
        int n = sc.nextInt();

        // counting bits
        int count = 0;

        while (n != 0) {
            count += (n & 1);
            n = n >> 1;
        }

        // display output
        System.out.println("Set Bits = " + count);
    }
}
