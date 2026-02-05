import java.util.Scanner;
public class EmployeeSalaryCalculator{
    public static void main(String[] args){
        // Scanner class for input
        Scanner sc = new Scanner(System.in);

        // input
        System.out.println("Enter base salary:");
        double basesalary = sc.nextDouble();

        // hra and da
        double hra,da;
        if (basesalary>=30000){
            hra =basesalary*0.2;
            da = basesalary*0.15;
        }
        else {
            hra = basesalary*0.1;
            da = basesalary*0.08;
        }

        //pf
        double pf=0.12*basesalary;

        //net salary
        double netsalary = (basesalary+hra+da)-pf;

        //display
        System.out.println("Net Salary : "+netsalary);
        sc.close();

    }

}