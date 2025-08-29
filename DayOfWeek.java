// Use a switch statement to display the day of the week (1 to 7)

public class DayOfWeek {
    public static void main(String[] args) {
        int week = 5;
        switch (week) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("sunday");
                break;

            default:
                System.out.println("You enter an invalid number");
                break;
        }
    }
}
