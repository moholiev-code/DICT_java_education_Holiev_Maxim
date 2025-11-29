import java.util.*;

public class Hangman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] words = {"python", "java", "javascript", "kotlin"};
        String word = words[new Random().nextInt(words.length)];

        char[] hidden = new char[word.length()];
        Arrays.fill(hidden, '-');

        Set<Character> guessed = new HashSet<>();

        System.out.println("HANGMAN");
        int attempts = 8;

        while (attempts > 0) {
            System.out.println(hidden);
            System.out.print("Input a letter: > ");
            char c = sc.next().charAt(0);

            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == c) {
                    hidden[i] = c;
                    found = true;
                }
            }

            if (!found) {
                System.out.println("That letter doesn't appear in the word");
            }

            attempts--;

            if (String.valueOf(hidden).equals(word)) {
                break;
            }
        }

        System.out.println("Thanks for playing!");
        System.out.println("We'll see how well you did in the next stage");
    }
}
