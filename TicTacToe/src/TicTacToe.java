import java.util.*;
public class TicTacToe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter cells: ");
        String cells = sc.nextLine();
        char[] c = cells.toCharArray();

        printGrid(c);

        evaluate(c);
    }
    static void printGrid(char[] c) {
        System.out.println("---------");
        System.out.println("| " + c[0] + " " + c[1] + " " + c[2] + " |");
        System.out.println("| " + c[3] + " " + c[4] + " " + c[5] + " |");
        System.out.println("| " + c[6] + " " + c[7] + " " + c[8] + " |");
        System.out.println("---------");
    }
    static void evaluate(char[] c) {
        int xCount = 0;
        int oCount = 0;

        for (char ch : c) {
            if (ch == 'X') xCount++;
            if (ch == 'O') oCount++;
        }

        boolean xWins = checkWin(c, 'X');
        boolean oWins = checkWin(c, 'O');

        if (Math.abs(xCount - oCount) > 1) {
            System.out.println("Impossible");
        } else if (xWins && oWins) {
            System.out.println("Impossible");
        } else if (xWins) {
            System.out.println("X wins");
        } else if (oWins) {
            System.out.println("O wins");
        } else if (new String(c).contains("_")) {
            System.out.println("Game not finished");
        } else {
            System.out.println("Draw");
        }
    }

    static boolean checkWin(char[] c, char p) {
        return (c[0] == p && c[1] == p && c[2] == p) ||
                (c[3] == p && c[4] == p && c[5] == p) ||
                (c[6] == p && c[7] == p && c[8] == p) ||
                (c[0] == p && c[3] == p && c[6] == p) ||
                (c[1] == p && c[4] == p && c[7] == p) ||
                (c[2] == p && c[5] == p && c[8] == p) ||
                (c[0] == p && c[4] == p && c[8] == p) ||
                (c[2] == p && c[4] == p && c[6] == p);
    }
}