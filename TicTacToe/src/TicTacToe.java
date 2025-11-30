import java.util.*;
public class TicTacToe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter cells: ");
        String cells = sc.nextLine();

        char[] c = cells.toCharArray();

        System.out.println("---------");
        System.out.println("| " + c[0] + " " + c[1] + " " + c[2] + " |");
        System.out.println("| " + c[3] + " " + c[4] + " " + c[5] + " |");
        System.out.println("| " + c[6] + " " + c[7] + " " + c[8] + " |");
        System.out.println("---------");
    }
}