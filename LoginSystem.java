import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // predefined username and passwsord
        String username = "Jahnavi";
        String password = "2806";


        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter username: ");
            String un = sc.next();

            System.out.print("Enter password: ");
            String pass = sc.next();

            if (un.equals(username) && pass.equals(password)) {
                System.out.println("Login Successful");
                break;
            }
            else {
                System.out.println("Wrong Credentials");
                attempts++;
            }
        }

        if (attempts == 3) {
            System.out.println("Account Locked!");
        }
    }
}
