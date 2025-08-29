// Check if a given year is a leap year using relational and logical operators

public class Leap_Year {
    public static void main(String[] args) {
        int year = 1900;
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " is a leap Year");
        } else {
            System.out.println(year + " is a not leap Year");
        }
    }
}
