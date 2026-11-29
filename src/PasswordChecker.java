import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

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

        // Checks 2-4: character variety
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else {
                hasSymbol = true;
            }
        }

        if (hasUpper && hasLower) {
            score++;
        } else {
            tips.add("Use both uppercase and lowercase letters.");
        }

        if (hasDigit) {
            score++;
        } else {
            tips.add("Add at least one number.");
        }

        if (hasSymbol) {
            score++;
        } else {
            tips.add("Add a symbol like ! or #.");
        }

        // Check 5: common password
        boolean isCommon = commonPasswords.contains(password.toLowerCase());
        if (isCommon) {
            tips.add("This is one of the most common passwords. Hackers try these first, so pick something unique.");
        } else {
            score++;
        }

        // Check 6 (V2): patterns
        boolean hasPattern = false;
        if (hasRepeatedChars(password)) {
            hasPattern = true;
            tips.add("Avoid repeating the same character 3+ times in a row (like \"aaa\").");
        }
        if (hasSequence(password)) {
            hasPattern = true;
            tips.add("Avoid sequences like \"123\" or \"abc\".");
        }

        // Rating
        String rating;
        if (isCommon || score <= 2) {
            rating = "Weak";
        } else if (score <= 4 || hasPattern) {
            rating = "Medium";
        } else {
            rating = "Strong";
        }

        // Print results (always last)
        System.out.println("Strength: " + rating + " (" + score + "/5)");
        if (tips.isEmpty()) {
            System.out.println("Nice! No problems found.");
        } else {
            System.out.println("Tips to make it stronger:");
            for (String tip : tips) {
                System.out.println("- " + tip);
            }
        }
    }

    public static boolean hasRepeatedChars(String password) {
        for (int i = 0; i < password.length() - 2; i++) {
            char c = password.charAt(i);
            if (c == password.charAt(i + 1) && c == password.charAt(i + 2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasSequence(String password) {
        String lower = password.toLowerCase();
        for (int i = 0; i < lower.length() - 2; i++) {
            char a = lower.charAt(i);
            char b = lower.charAt(i + 1);
            char c = lower.charAt(i + 2);
            if (b == a + 1 && c == b + 1) {
                return true;
            }
        }
        return false;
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