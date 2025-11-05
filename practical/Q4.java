import java.util.*;

public class Q4 {
// public class MatrixOps {
    static int[][] read(Scanner sc, int r, int c, String name) {
        System.out.println("Enter " + name + " (" + r + "x" + c + "):");
        int[][] m = new int[r][c];
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) m[i][j] = sc.nextInt();
        return m;
    }

    static void print(int[][] m, String label) {
        System.out.println(label + ":");
        for (int[] row : m) System.out.println(Arrays.toString(row));
    }

    static int[][] add(int[][] a, int[][] b) {
        int r = a.length, c = a[0].length;
        int[][] res = new int[r][c];
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) res[i][j] = a[i][j] + b[i][j];
        return res;
    }

    static int[][] sub(int[][] a, int[][] b) {
        int r = a.length, c = a[0].length;
        int[][] res = new int[r][c];
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) res[i][j] = a[i][j] - b[i][j];
        return res;
    }

    static int[][] mul(int[][] a, int[][] b) {
        int r = a.length, c = b[0].length, n = b.length;
        int[][] res = new int[r][c];
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) for (int k = 0; k < n; k++) res[i][j] += a[i][k] * b[k][j];
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Rows and cols for A & B: ");
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] A = read(sc, r, c, "Matrix A"), B = read(sc, r, c, "Matrix B");

        print(add(A, B), "A + B");
        print(sub(A, B), "A - B");

        System.out.print("Cols for B (for A*B): ");
        int c2 = sc.nextInt();
        int[][] B2 = read(sc, c, c2, "Matrix B (for multiplication)");
        print(mul(A, B2), "A * B");

        sc.close();
    }
}







// import java.util.Scanner;

// public class MatrixOperations {

//     // Function to add two matrices
//     static int[][] add(int[][] A, int[][] B) {
//         int rows = A.length, cols = A[0].length;
//         int[][] result = new int[rows][cols];
//         for (int i = 0; i < rows; i++)
//             for (int j = 0; j < cols; j++)
//                 result[i][j] = A[i][j] + B[i][j];
//         return result;
//     }

//     // Function to subtract two matrices
//     static int[][] subtract(int[][] A, int[][] B) {
//         int rows = A.length, cols = A[0].length;
//         int[][] result = new int[rows][cols];
//         for (int i = 0; i < rows; i++)
//             for (int j = 0; j < cols; j++)
//                 result[i][j] = A[i][j] - B[i][j];
//         return result;
//     }

//     // Function to multiply two matrices
//     static int[][] multiply(int[][] A, int[][] B) {
//         int rows = A.length, cols = B[0].length, common = A[0].length;
//         int[][] result = new int[rows][cols];
//         for (int i = 0; i < rows; i++)
//             for (int j = 0; j < cols; j++)
//                 for (int k = 0; k < common; k++)
//                     result[i][j] += A[i][k] * B[k][j];
//         return result;
//     }

//     // Function to read a matrix
//     static int[][] readMatrix(Scanner sc, int rows, int cols, String name) {
//         int[][] matrix = new int[rows][cols];
//         System.out.println("Enter elements of " + name + ":");
//         for (int i = 0; i < rows; i++)
//             for (int j = 0; j < cols; j++)
//                 matrix[i][j] = sc.nextInt();
//         return matrix;
//     }

//     // Function to print a matrix
//     static void printMatrix(int[][] matrix, String label) {
//         System.out.println(label + ":");
//         for (int[] row : matrix) {
//             for (int val : row)
//                 System.out.print(val + "\t");
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         // Input dimensions
//         System.out.print("Enter number of rows and columns for matrices A and B: ");
//         int rows = sc.nextInt(), cols = sc.nextInt();

//         // Read matrices
//         int[][] A = readMatrix(sc, rows, cols, "Matrix A");
//         int[][] B = readMatrix(sc, rows, cols, "Matrix B");

//         // Perform addition and subtraction
//         printMatrix(add(A, B), "Addition (A + B)");
//         printMatrix(subtract(A, B), "Subtraction (A - B)");

//         // For multiplication, ask for compatible dimensions
//         System.out.print("Enter number of columns for Matrix B (for multiplication): ");
//         int bCols = sc.nextInt();
//         System.out.println("Enter elements of Matrix B (for multiplication):");
//         int[][] B2 = readMatrix(sc, cols, bCols, "Matrix B (for multiplication)");

//         // Perform multiplication
//         printMatrix(multiply(A, B2), "Multiplication (A × B)");

//         sc.close();
//     }
// }
