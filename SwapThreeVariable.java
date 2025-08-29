// Write a program to swap values of three variables in circular order. (A → B, B → C, C → A)

public class SwapThreeVariable {
    public static void main(String[] args) {
        int a = 10, b = 20, c = 30;
        int temp;

        System.out.println("Before Swapping : ");
        System.out.println("a : " + a + ", b : " + b + ", c : " + c);

        temp = a;
        a = b;
        b = c;
        c = temp;

        System.out.println("After Swapping : ");
        System.out.println("a : " + a + ", b : " + b + ", c : " + c);
    }
}

// Some Incorrect
