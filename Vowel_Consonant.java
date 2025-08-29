// Take a character input and check whether it is a vowel or consonant

public class Vowel_Consonant {
    public static void main(String[] args) {
        char var = 'I';
        if (var == 'a' || var == 'e' || var == 'i' || var == 'o' || var == 'u' || var == 'A' || var == 'E' || var == 'I'
                || var == 'O' || var == 'U') {
            System.out.println("consonant");
        } else {
            System.out.println("vowel");
        }
    }
}
