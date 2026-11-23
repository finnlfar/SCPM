import java.util.Scanner;
import java.util.ArrayList;

//this is the class which is used to make the user password entry objects. They can add the website, UnP and store it in an array.

 class passwordEntry {
    String website;
    String username;
    String password;

    // constructor
    public passwordEntry(String website, String username, String password) {
        this.website = website;
        this.username = username;
        this.password = password;

    }

}
// Super Cool Password Manager
public class SCPM {

    // this method is used to check the strength of the password, it will evaluate
    // the passwords length and complexity. Each check will score either a 1 or a 0,
    // with the total being maximum of 5. Anything 4 or above is strong, 2-3 is
    // medium, and 1 or below is weak. There is a cutoff of 12 characters as a
    // password above a 12 character limit is out of scope for my password manager.

    // static variable - used to store all password entries for the program. Needs
    // to be static so addpassword can see it.
    static ArrayList<passwordEntry> passwordList = new ArrayList<>();

    // uses a for loop to loop through the arraylist and display all entries
    public static void viewPassword() {
        if (passwordList.isEmpty()) {
            System.out.println("No passwords stored");
            return;
        }

        for (passwordEntry entry : passwordList) {
            System.out.println("Website: " + entry.website);
            System.out.println("Username: " + entry.username);
            System.out.println("Password: " + entry.password);
            System.out.println();
        }

    }

    public static void addPassword(Scanner scanner) {
        // website user input
        System.out.println("Please enter the website you wish to store your login:");
        String website = scanner.nextLine();

        // username user input
        System.out.println("Please enter the username you wish to store your login:");
        String username = scanner.nextLine();

        // password user input
        System.out.println("Please enter the password you wish to store your login:");
        String password = scanner.nextLine();

        // Creates a new passwordEntry object using the entered values
        passwordEntry newEntry = new passwordEntry(website, username, password);

        // Stores new object in arraylist
        passwordList.add(newEntry);

        System.out.println("Password for " + newEntry.website + " saved successfully.");
    }

    public static void strengthChecker(Scanner scanner) {

        String password;

        // this do while checks the password length, if password is too long itll get
        // rejected
        do {
            System.out.println("Enter your password (12 characters or less): ");
            password = scanner.nextLine();

            if (password.length() > 12) {
                System.out.println("Password is too long. Please try again.");
            }
        } while (password.length() > 12);
        System.out.println("Password is valid.");

        // strength score, this gets added to each time it passes a certain check
        int strengthScore = 0;

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;

        // checks each character in the password entered and looks for upper case and
        // special characters (numbers, etc)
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
        int choice;
        do {
            System.out.println(
                    "Welcome to SCPM, Please choose an option: 1. Check Password Strength 2. Add a password entry 3. View current passwords 4. Exit");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    strengthChecker(scanner);
                    break;
                case 2:
                    addPassword(scanner);
                    break;
                case 3:
                    viewPassword();
                    break;
                case 4:
                    System.out.println("Goodbye.");
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 4);

    }
}
