import java.util.Scanner;

public class SCPM {

    // this method is used to check the strength of the password, it will evaluate
    // the passwords length and complexity. Each check will score either a 1 or a 0,
    // with the total being maximum of 5. Anything 4 or above is strong, 2-3 is
    // medium, and 1 or below is weak. There is a cutoff of 12 characters as a
    // password above a 12 character limit is out of scope for my password manager.
    public static void strengthChecker(Scanner scanner) {

        String password;

        do {
            System.out.println("Enter your password (12 characters or less): ");
            password = scanner.nextLine();

            if (password.length() > 12) {
                System.out.println("Password is too long. Please try again.");
            }
        } while (password.length() > 12);
        System.out.println("Password is valid.");

        int strengthScore = 0;

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;

        for (int i = 0; i < password.length(); i++) {
            char currentChar = password.charAt(i);
            if (Character.isUpperCase(currentChar)) {
                hasUppercase = true;
            }
            if (Character.isLowerCase(currentChar)) {
                hasLowercase = true;
            }
            if (Character.isDigit(currentChar)) {
                hasDigit = true;
            }

        }

        if (password.length() >= 8) {
            strengthScore++;
        }
        if (hasUppercase) {
            strengthScore++;
        }
        if (hasLowercase) {
            strengthScore++;
        }
        if (hasDigit) {
            strengthScore++;
        }

        if (strengthScore <= 2) {
            System.out.println("Password strength: Weak");
        } else if (strengthScore <= 4) {
            System.out.println("Password strength: Medium");
        } else {
            System.out.println("Password strength: Strong");
        }

    }



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to SCPM, Please choose an option: 1. Check Password Strength 2. Exit");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        switch (choice) {
            case 1:
                strengthChecker(scanner);
                break;
            case 2:
                System.out.println("Goodbye!");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
}

