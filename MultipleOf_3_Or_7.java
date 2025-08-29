// Check whether a number is a multiple of 3 or 7

public class MultipleOf_3_Or_7 {
    public static void main(String[] args) {
        int num = 12;
        if (num % 3 == 0 || num % 7 == 0) {
            System.out.println("Number is multiple of 3 and 7");
        } else {
            System.out.println("Number is not a multiple of 3 and 7");

        }
    }
}
