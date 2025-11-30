import java.util.*;
public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) board[i][j] = ' ';
        }

        printBoard(board);

        char current = 'X';
        while (true) {
            System.out.print("Enter the coordinates: ");
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");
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

            int row = y - 1; // вторая координата — строка (сверху вниз)
            int col = x - 1; // первая — столбец (слева направо)

            if (board[row][col] != ' ') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            board[row][col] = current;
            printBoard(board);

            // Проверяем состояние: победа или ничья
            if (isWinner(board, current)) {
                System.out.println(current + " wins");
                break;
            }

            if (isDraw(board)) {
                System.out.println("Draw");
                break;
            }

            // меняем игрока
            current = (current == 'X') ? 'O' : 'X';
        }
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

    private static boolean isWinner(char[][] b, char p) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p) return true;
        }
        for (int j = 0; j < 3; j++) {
            if (b[0][j] == p && b[1][j] == p && b[2][j] == p) return true;
        }
        if (b[0][0] == p && b[1][1] == p && b[2][2] == p) return true;
        if (b[0][2] == p && b[1][1] == p && b[2][0] == p) return true;

        return false;
    }

    private static boolean isDraw(char[][] b) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (b[i][j] == ' ') return false;
            }
        }
        return true;
    }
}