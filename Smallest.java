// Write a program to find the smallest of three numbers using if-else

public class Smallest {
    public static void main(String[] args) {
        int first = 80;
        int second = 30;
        int third = 50;

        if (first < second && first < third) {
            System.out.println("First number is the smallest number");
        } else {
            if (second < third) {
                System.out.println("Second number is the smallest number");
            } else {
                System.out.println("Third number is the smallest number");
            }
        }
    }
}
