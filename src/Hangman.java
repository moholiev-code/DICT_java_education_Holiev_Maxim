import java.util.*;

public class Hangman {
    private static final String[] WORDS = {"python", "java", "javascript", "kotlin"};
    private static final int MAX_LIVES = 8;
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("HANGMAN");
        while (true) {
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: ");
            String command = SC.nextLine().trim();

            if ("play".equals(command)) {
                playGame();
            } else if ("exit".equals(command)) {
                break;
            }
        }
    }

    private static void playGame() {
        String word = chooseRandomWord();
        char[] masked = new char[word.length()];
        Arrays.fill(masked, '-');

        Set<Character> correctGuessed = new HashSet<>();
        Set<Character> wrongGuessed = new HashSet<>();

        int lives = MAX_LIVES;

        while (lives > 0) {
            System.out.println();
            System.out.println(String.valueOf(masked));
            System.out.print("Input a letter: > ");
            String input = SC.nextLine();

            if (input.length() != 1) {
                System.out.println("You should input a single letter");
                continue;
            }

            char c = input.charAt(0);

            if (c < 'a' || c > 'z') {
                System.out.println("Please enter a lowercase English letter");
                continue;
            }

            boolean alreadyGuessed = correctGuessed.contains(c) || wrongGuessed.contains(c);

            // Повторна буква
            if (alreadyGuessed) {
                System.out.println("No improvements");
                lives--;
                continue;
            }

            boolean found = false;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == c) {
                    masked[i] = c;
                    found = true;
                }
            }

            if (found) {
                correctGuessed.add(c);
                if (String.valueOf(masked).equals(word)) {
                    System.out.println();
                    System.out.println(String.valueOf(masked));
                    System.out.println("You guessed the word!");
                    System.out.println("You survived!");
                    return;
                }
            } else {
                wrongGuessed.add(c);
                System.out.println("That letter doesn't appear in the word");
                lives--;
            }
        }

        System.out.println();
        System.out.println(String.valueOf(masked));
        System.out.println("You lost!");
    }

    private static String chooseRandomWord() {
        Random rnd = new Random();
        return WORDS[rnd.nextInt(WORDS.length)];
    }
}
