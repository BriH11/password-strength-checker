import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.ArrayList;

public class PasswordChecker {

    public static void checkPassword(String password, HashSet<String> commonPasswords) {
        int score = 0;
        ArrayList<String> tips = new ArrayList<>();

        // Check 1: length
        if (password.length() >= 8) {
            score++;
        } else {
            tips.add("Make it at least 8 characters long (yours is " + password.length() + ").");
        }

        System.out.println("Score so far: " + score);
        for (String tip : tips) {
            System.out.println("- " + tip);
        }
    }
    public static HashSet<String> loadCommonPasswords(String fileName) {
        HashSet<String> commonPasswords = new HashSet<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                commonPasswords.add(line.trim().toLowerCase());
            }
        } catch (IOException e) {
            System.out.println("Could not load common passwords file: " + e.getMessage());
        }

        return commonPasswords;
    }

    public static void main(String[] args) {
        HashSet<String> commonPasswords = loadCommonPasswords("data/common-passwords.txt");
        System.out.println("Loaded " + commonPasswords.size() + " common passwords.");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Password Strength Checker");

        while (true) {
            System.out.print("\nEnter a password (or type 'quit'): ");
            String password = scanner.nextLine();

            if (password.equals("quit")) {
                System.out.println("Bye! Stay safe out there.");
                break;
            }

            checkPassword(password, commonPasswords);
        }

        scanner.close();
    }
}