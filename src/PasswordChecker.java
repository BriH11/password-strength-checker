import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Password Strength Checker");

        while (true) {
            System.out.print("\nEnter a password (or type 'quit'): ");
            String password = scanner.nextLine();

            if (password.equals("quit")) {
                System.out.println("Bye! Stay safe out there.");
                break;
            }

            System.out.println("You entered " + password.length() + " characters.");
        }

        scanner.close();
    }
}