// Check whether a character is uppercase, lowercase, digit or special symbol

public class UppercaseLowercase {
    public static void main(String[] args) {

        char var = '*';

        if ((int) var >= 65 && (int) var <= 90) {
            System.out.println("Uppercase");
        } else {
            if ((int) var >= 97 && (int) var <= 122) {
                System.out.println("Lowercase");
            } else {
                if ((int) var >= 48 && (int) var <= 57) {
                    System.out.println("digits");
                } else {
                    System.out.println("Special characters");
                }
            }

        }
    }
}
