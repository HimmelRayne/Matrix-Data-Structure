import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MatrixManipulator {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int[][] matrix = createMatrix();
        boolean running = true;

        while (running) {
            System.out.println("\n==============================");
            System.out.println("         MENU MATRIKS         ");
            System.out.println("==============================");
            System.out.println("1. Sorting Matrix");
            System.out.println("   1a. Row-wise");
            System.out.println("   1b. Column-wise");
            System.out.println("2. Rotate Matrix");
            System.out.println("   2a. Clockwise by 1");
            System.out.println("   2b. Counter-Clockwise by 1");
            System.out.println("   2c. 90 degrees");
            System.out.println("   2d. 180 degrees");
            System.out.println("3. Matrix Traversal");
            System.out.println("   3a. Row-wise");
            System.out.println("   3b. Column-wise");
            System.out.println("4. Print matrix in spiral form");
            System.out.println("5. Transpose matrix");
            System.out.println("6. Quit");
            
            System.out.print("\nPilih menu (misal: 1a, 2c, 5, 6): ");
            String choice = scanner.next().toLowerCase();

            switch (choice) {
                case "1a":
                    matrix = sortRowWise(matrix);
                    printMatrix(matrix);
                    break;
                case "1b":
                    matrix = sortColWise(matrix);
                    printMatrix(matrix);
                    break;
                case "2a":
                    matrix = rotateCW1(matrix);
                    printMatrix(matrix);
                    break;
                case "2b":
                    matrix = rotateCCW1(matrix);
                    printMatrix(matrix);
                    break;
                case "2c":
                    matrix = rotate90(matrix);
                    printMatrix(matrix);
                    break;
                case "2d":
                    matrix = rotate180(matrix);
                    printMatrix(matrix);
                    break;
                case "3a":
                    traverseRow(matrix);
                    break;
                case "3b":
                    traverseCol(matrix);
                    break;
                case "4":
                    printSpiral(matrix);
                    break;
                case "5":
                    matrix = transpose(matrix);
                    printMatrix(matrix);
                    break;
                case "6":
                    System.out.println("Keluar dari program. Sampai jumpa!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        }
        scanner.close();
    }

    // Input & Validation
    private static int getValidInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harap masukkan angka bulat.");
                scanner.next(); // Bersihkan buffer input
            }
        }
    }

    private static int[][] createMatrix() {
        System.out.println("\n--- Inisialisasi Matriks ---");
        int rows = getValidInt("Masukkan jumlah baris: ");
        int cols = getValidInt("Masukkan jumlah kolom: ");
        
        int[][] mat = new int[rows][cols];
        System.out.println("Masukkan elemen matriks baris demi baris:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat[i][j] = getValidInt("Elemen [" + i + "][" + j + "]: ");
            }
        }
        return mat;
    }

    private static void printMatrix(int[][] mat) {
        System.out.println("\nHasil Matriks:");
        for (int[] row : mat) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
        System.out.println("--------------------");
    }

    // 1. Sorting Matrix
    private static int[][] sortRowWise(int[][] mat) {
        int[][] res = copyMatrix(mat);
        for (int[] row : res) {
            Arrays.sort(row);
        }
        return res;
    }

    private static int[][] sortColWise(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] res = copyMatrix(mat);
        
        for (int j = 0; j < cols; j++) {
            int[] tempCol = new int[rows];
            for (int i = 0; i < rows; i++) {
                tempCol[i] = res[i][j];
            }
            Arrays.sort(tempCol);
            for (int i = 0; i < rows; i++) {
                res[i][j] = tempCol[i];
            }
        }
        return res;
    }

    // 2. Rotate Matrix
    private static int[][] rotateCW1(int[][] mat) {
        int[][] res = copyMatrix(mat);
        int rows = res.length, cols = res[0].length;
        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;

        while (left < right && top < bottom) {
            int prev = res[top + 1][left];
            for (int i = left; i <= right; i++) {
                int curr = res[top][i];
                res[top][i] = prev;
                prev = curr;
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                int curr = res[i][right];
                res[i][right] = prev;
                prev = curr;
            }
            right--;
            for (int i = right; i >= left; i--) {
                int curr = res[bottom][i];
                res[bottom][i] = prev;
                prev = curr;
            }
            bottom--;
            for (int i = bottom; i >= top; i--) {
                int curr = res[i][left];
                res[i][left] = prev;
                prev = curr;
            }
            left++;
        }
        return res;
    }

    private static int[][] rotateCCW1(int[][] mat) {
        int[][] res = copyMatrix(mat);
        int rows = res.length, cols = res[0].length;
        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;

        while (left < right && top < bottom) {
            int prev = res[top][left + 1];
            for (int i = top; i <= bottom; i++) {
                int curr = res[i][left];
                res[i][left] = prev;
                prev = curr;
            }
            left++;
            for (int i = left; i <= right; i++) {
                int curr = res[bottom][i];
                res[bottom][i] = prev;
                prev = curr;
            }
            bottom--;
            for (int i = bottom; i >= top; i--) {
                int curr = res[i][right];
                res[i][right] = prev;
                prev = curr;
            }
            right--;
            for (int i = right; i >= left; i--) {
                int curr = res[top][i];
                res[top][i] = prev;
                prev = curr;
            }
            top++;
        }
        return res;
    }

    private static int[][] rotate90(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] res = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[j][rows - 1 - i] = mat[i][j];
            }
        }
        return res;
    }

    private static int[][] rotate180(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] res = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[rows - 1 - i][cols - 1 - j] = mat[i][j];
            }
        }
        return res;
    }

    // 3. Matrix Traversal
    private static void traverseRow(int[][] mat) {
        System.out.println("\nRow-wise Traversal:");
        for (int[] row : mat) {
            for (int val : row) {
                System.out.print(val + " ");
            }
        }
        System.out.println();
    }

    private static void traverseCol(int[][] mat) {
        System.out.println("\nColumn-wise Traversal:");
        int rows = mat.length, cols = mat[0].length;
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                System.out.print(mat[i][j] + " ");
            }
        }
        System.out.println();
    }

    // 4. Spiral Print
    private static void printSpiral(int[][] mat) {
        System.out.println("\nSpiral Print:");
        int top = 0, bottom = mat.length - 1;
        int left = 0, right = mat[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) System.out.print(mat[top][i] + " ");
            top++;
            for (int i = top; i <= bottom; i++) System.out.print(mat[i][right] + " ");
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) System.out.print(mat[bottom][i] + " ");
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) System.out.print(mat[i][left] + " ");
                left++;
            }
        }
        System.out.println();
    }

    // 5. Transpose
    private static int[][] transpose(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;
        int[][] res = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[j][i] = mat[i][j];
            }
        }
        return res;
    }

    // Helper: Copy Matrix
    private static int[][] copyMatrix(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;
        int[][] res = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(mat[i], 0, res[i], 0, cols);
        }
        return res;
    }
}