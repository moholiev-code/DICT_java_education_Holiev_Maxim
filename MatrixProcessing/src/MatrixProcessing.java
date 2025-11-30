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
    public Matrix add(Matrix other) {
        if (rows != other.rows || cols != other.cols) return null;
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][j] = data[i][j] + other.data[i][j];
        return result;
    }

    public Matrix multiplyByConstant(double k) {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][j] = data[i][j] * k;
        return result;
    }

    public Matrix multiply(Matrix b) {
        if (cols != b.rows) return null;
        Matrix result = new Matrix(rows, b.cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < b.cols; j++)
                for (int k = 0; k < cols; k++)
                    result.data[i][j] += data[i][k] * b.data[k][j];
        return result;
    }

    public Matrix transposeMain() {
        Matrix result = new Matrix(cols, rows);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[j][i] = data[i][j];
        return result;
    }

    public Matrix transposeSide() {
        Matrix result = new Matrix(cols, rows);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[cols - 1 - j][rows - 1 - i] = data[i][j];
        return result;
    }

    public Matrix transposeVertical() {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][cols - 1 - j] = data[i][j];
        return result;
    }
    public Matrix transposeHorizontal() {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[rows - 1 - i][j] = data[i][j];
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

        while (true) {
            System.out.println("1. Add matrices");
            System.out.println("2. Multiply matrix by a constant");
            System.out.println("3. Multiply matrices");
            System.out.println("4. Transpose matrix");
            System.out.println("0. Exit");
            System.out.print("Your choice: > ");
            int choice = sc.nextInt();

            if (choice == 0) break;

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter size of first matrix: > ");
                    Matrix a = Matrix.readMatrix(sc);
                    System.out.print("Enter size of second matrix: > ");
                    Matrix b = Matrix.readMatrix(sc);
                    Matrix sum = a.add(b);
                    if (sum == null) System.out.println("The operation cannot be performed.");
                    else {
                        System.out.println("The result is:");
                        sum.print();
                    }
                }
                case 2 -> {
                    System.out.print("Enter size of matrix: > ");
                    Matrix a = Matrix.readMatrix(sc);
                    System.out.print("Enter constant: > ");
                    double k = sc.nextDouble();
                    System.out.println("The result is:");
                    a.multiplyByConstant(k).print();
                }
                case 3 -> {
                    System.out.print("Enter size of first matrix: > ");
                    Matrix a = Matrix.readMatrix(sc);
                    System.out.print("Enter size of second matrix: > ");
                    Matrix b = Matrix.readMatrix(sc);
                    Matrix product = a.multiply(b);
                    if (product == null) System.out.println("The operation cannot be performed.");
                    else {
                        System.out.println("The result is:");
                        product.print();
                    }
                }
                case 4 -> {
                    System.out.println("1. Main diagonal");
                    System.out.println("2. Side diagonal");
                    System.out.println("3. Vertical line");
                    System.out.println("4. Horizontal line");
                    System.out.print("Your choice: > ");
                    int tChoice = sc.nextInt();
                    System.out.print("Enter matrix size: > ");
                    Matrix m = Matrix.readMatrix(sc);
                    Matrix result;
                    switch (tChoice) {
                        case 1 -> result = m.transposeMain();
                        case 2 -> result = m.transposeSide();
                        case 3 -> result = m.transposeVertical();
                        case 4 -> result = m.transposeHorizontal();
                        default -> {
                            System.out.println("Invalid choice."); continue;
                        }
                    }
                    System.out.println("The result is:");
                    result.print();
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}