import java.util.*;
public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter cells: ");
        String line = scanner.nextLine();
        if (line.length() < 9) {
            line = String.format("%-9s", line).replace(' ', '_');
        } else if (line.length() > 9) {
            line = line.substring(0, 9);
        }

        char[][] board = new char[3][3];
        for (int i = 0; i < 9; i++) {
            char ch = line.charAt(i);
            if (ch == '_' || ch == ' ') ch = ' ';
            board[i / 3][i % 3] = ch;
        }

        printBoard(board);

        while (true) {
            System.out.print("Enter the coordinates: ");
            String input = scanner.nextLine().trim();
            String[] parts = input.split("\\s+");
            if (parts.length != 2) {
                System.out.println("You should enter numbers!");
                continue;
            }

            int x, y;
            try {
                x = Integer.parseInt(parts[0]);
                y = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("You should enter numbers!");
                continue;
            }

            if (x < 1 || x > 3 || y < 1 || y > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            int row = y - 1;
            int col = x - 1;

            if (board[row][col] != ' ') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            board[row][col] = 'X';
            break;
        }

        printBoard(board);
    }

    private static void printBoard(char[][] b) {
        System.out.println("---------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                char ch = b[i][j];
                System.out.print((ch == ' ' ? '_' : ch) + " ");
            }
            System.out.println("|");
        }
        System.out.println("---------");
    }
}