import java.util.*;

class Matrix {
    private int rows;
    private int cols;
    private double[][] data;

    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        data = new double[rows][cols];
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public double[][] getData() { return data; }

    public void read(Scanner sc) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] = sc.nextDouble();
    }

    public Matrix add(Matrix other) {
        if (rows != other.rows || cols != other.cols)
            return null;

        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][j] = data[i][j] + other.data[i][j];

        return result;
    }

    public void print() {
        for (double[] row : data) {
            for (double v : row)
                System.out.print((v % 1 == 0 ? (int)v : v) + " ");
            System.out.println();
        }
    }
}

public class MatrixProcessing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r1 = sc.nextInt(), c1 = sc.nextInt();
        Matrix A = new Matrix(r1, c1);
        A.read(sc);

        int r2 = sc.nextInt(), c2 = sc.nextInt();
        Matrix B = new Matrix(r2, c2);
        B.read(sc);

        Matrix sum = A.add(B);

        if (sum == null) {
            System.out.println("ERROR");
        } else {
            sum.print();
        }
    }
}