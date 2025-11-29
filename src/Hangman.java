import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("HANGMAN");
        System.out.println("The game will be available soon.");
        String guess = sc.nextLine();
        String word = "java";

        if (guess.equals(word)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }
    }
}
