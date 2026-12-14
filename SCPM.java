import java.util.Scanner;
import java.util.ArrayList;

// Super Cool Password Manager
public class SCPM {

    // Constant variable for initial log in. is a constant varaible to remove
    // possibility of password being overwritten.
    private static final String adminPassword = "H8lL0WorLD.";

    // static variable - used to store all password entries for the program. Needs
    // to be static to maintain single shared list of passwords available to static
    // methods in SCPM.
    static ArrayList<PasswordEntry> passwordList = new ArrayList<>();

    // method where you add the password to an Arraylist
    public static void addPassword(Scanner scanner) {
        // website user input
        System.out.println("Please enter the website you wish to store your login:");
        String website = scanner.nextLine();

        while (website.isBlank()) {
            System.out.println("Website cannot be empty. Please try again:");
            website = scanner.nextLine();
        }

        // username user input
        System.out.println("Please enter the username you wish to store your login:");
        String username = scanner.nextLine();
        

        // password user input
        System.out.println("Please enter the password you wish to store your login:");
        String password = scanner.nextLine();

        // Creates a new passwordEntry object using the entered values
        PasswordEntry newEntry = new PasswordEntry(website, username, password);

        // Stores new object in arraylist
        passwordList.add(newEntry);

        System.out.println("Password for " + newEntry.getWebsite() + " saved successfully.");
    }

    // method for searching specific entries by website

    public static void searchPassword(Scanner scanner) {
        System.out.println("Enter a website to search for:");
        String searchWebsite = scanner.nextLine();
        searchWebsite = searchWebsite.toLowerCase();

        boolean found = false;

        for (PasswordEntry entry : passwordList) {

            if (entry.getWebsite().equals(searchWebsite)) {
                System.out.println("--------------------");
                System.out.println("Website: " + entry.getWebsite());
                System.out.println("Username:" + entry.getUsername());
                System.out.println("Password:" + entry.getPassword());
                System.out.println("--------------------");

                found = true;
                int deleteChoice;
                // once entry is found, optin given to delete entry or continue enhanced loop
                do {

                    System.out.println("1. Delete password");
                    System.out.println("2.Exit");
                    System.out.println("3. Find next entry");

                    // pulled and adapted from main menu input validation
                    if (scanner.hasNextInt()) {
                        deleteChoice = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        scanner.nextLine();
                        deleteChoice = 0;
                    }
                    switch (deleteChoice) {
                        case 1:
                            deletePassword(entry, scanner);
                            return;

                        case 2:
                            System.out.println("Returning to main menu...");
                            return;

                        case 3:
                            break;

                        default:
                            System.out.println("Invalid option. Please try again, using a number 1-3");
                    }

                } while (deleteChoice != 1 && deleteChoice != 2 && deleteChoice != 3);

            }
        }
        if (!found) {
            System.out.println("No matching entries found");

        } else {
            System.out.println("No more entries found, returning to main menu...");
        }

    }

    public static void deletePassword(PasswordEntry entry, Scanner scanner) {
        if (authenticate(scanner)) {
            passwordList.remove(entry);
            System.out.println("Password successfully deleted.");
        } else {
            System.out.println("Authentication failed. Password not deleted");
        }
    }

    // method where you input a password and it will evaluate its strength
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
        boolean hasSpecialCharacter = false;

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
            if (!Character.isLetterOrDigit(currentChar)) {
                hasSpecialCharacter = true;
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
        if (hasSpecialCharacter) {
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

    // A password managers inherent quality should be security, adding at the very
    // least a password is a form of authentication via a knowledge factor.
    public static boolean authenticate(Scanner scanner) {

        String enteredPassword;

        System.out.println("Hello Admin, please enter your password (IT IS IN THE README.MD)");
        enteredPassword = scanner.nextLine();

        if (enteredPassword.equals(adminPassword)) {
            System.out.println("Correct password, welcome ");
            return true;
        } else {
            return false;
        }

    }

    public static String getAdminpassword() {
        return adminPassword;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (authenticate(scanner) == false) {
            System.out.println("Incorrect, please try again");

        }
        int choice;
        do {
            System.out.println(
                    "Welcome to SCPM, Please choose an option: 1. Check Password Strength 2. Add a password entry 3. search password 4. exit");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                scanner.nextLine();
                choice = 0;
            }

            switch (choice) {
                case 1:
                    strengthChecker(scanner);
                    break;
                case 2:
                    addPassword(scanner);
                    break;
                case 3:
                    searchPassword(scanner);
                    break;
                case 4:
                    System.out.println("Goodbye.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 4);

    }
}
