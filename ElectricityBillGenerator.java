import java.util.Scanner;

public class ElectricityBillGenerator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // input
        System.out.println("Enter units");
        int unit = sc.nextInt();

        // fixed charges
        int fcharge=150;

        // bill calculation
        double bill;
        if (unit<=100){
            bill=(unit*2)+150;
        }
        else if(unit<=200){
            unit=unit-100;
            bill=(100*2)+(unit*3)+150;
        }
        else{
            unit=unit-200;
            bill=(100*2)+(100*3)+(unit*5)+150;
        }

        // display bill
        System.out.println("Final Bill: "+bill);
    }
}
