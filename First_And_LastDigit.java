// Write program to display first and last digit of a given number

public class First_And_LastDigit {
    public static void main(String[] args) {
        int num = 43251;
        int first_digit = num;

        int last_digit = num % 10;
        while (first_digit >= 10) {
            first_digit = first_digit / 10;
        }
        System.out.println("First Digit" + first_digit);
        System.out.println("Last Digit" + last_digit);
    }
}
