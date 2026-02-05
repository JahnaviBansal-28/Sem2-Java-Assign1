import java.util.Scanner;
public class  NumberClassificationTool {
    public static void main(String[] args){
        // Scanner class for input
        Scanner sc = new Scanner(System.in);

        // input
        System.out.println("Enter Integer");
        int num = sc.nextInt();

        // check positive or negative or 0
        if (num < 0){
            System.out.println("Negative");
        }
        else if (num > 0){
            System.out.println("Positive");
        }
        else {
            System.out.println("zero");
        }

        //check for even or odd
        if (num % 2 == 0){
            System.out.println("Even");
        }
        else {
            System.out.println("Odd");
        }

        // check divisibility by 5 and 7
        if (num % 5 == 0 && num % 7 == 0){
            System.out.println("Divisible by both 5 and 7");
        }
        else {
            System.out.println("Not divisible by 5 and 7");
        }
        sc.close();
    }

}