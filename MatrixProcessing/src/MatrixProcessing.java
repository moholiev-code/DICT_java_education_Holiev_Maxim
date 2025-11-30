import java.util.*;

class Matrix {
    private final int rows;
    private final int cols;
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

    public void print() {
        for (double[] row : data) {
            for (double v : row) {
                if (v == (long)v) System.out.print((long)v + " ");
                else System.out.printf("%.2f ", v);
            }
            System.out.println();
        }
    }
    public Matrix multiplyByConstant(double k) {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][j] = data[i][j] * k;
        return result;
    }

    public static Matrix readMatrix(Scanner sc) {
        int r = sc.nextInt();
        int c = sc.nextInt();
        Matrix m = new Matrix(r, c);
        m.read(sc);
        return m;
    }
}

public class MatrixProcessing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of matrix: > ");
        Matrix a = Matrix.readMatrix(sc);

        System.out.print("Enter constant: > ");
        double k = sc.nextDouble();

        Matrix result = a.multiplyByConstant(k);

        System.out.println("The result is:");
        result.print();
    }
}