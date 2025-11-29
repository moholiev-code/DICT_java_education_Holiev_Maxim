import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] words = {"python", "java", "javascript", "kotlin"};
        String word = words[new Random().nextInt(words.length)];

        String hint = word.substring(0, 2) + "-".repeat(word.length() - 2);

        System.out.println("HANGMAN");
        System.out.print("Guess the word " + hint + ": > ");
        String guess = sc.nextLine();

        if (guess.equals(word)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }
    }
}
