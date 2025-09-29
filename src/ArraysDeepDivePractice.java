import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         *
         * Semua latihan digabung dalam satu file ini.
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Membuat dan mengisi array 2D (matriks)
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        displayMatrix(matrix);

        // Latihan 2: Array 2D papan catur 3x3
        String[][] board = {
                {".", ".", "O"},
                {"O", "X", "."},
                {".", "O", "X"}
        };
        System.out.println("\nPapan Catur:");
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];

        int value = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = value++;
            }
        }
        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Baris " + i + " (" + jagged[i].length + "): " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] m2 = {{6, 5, 4}, {3, 2, 1}};
        System.out.println("Penjumlahan Matriks:");
        displayMatrix(addMatrices(m1, m2));
        System.out.println("Perkalian Scalar x2:");
        displayMatrix(multiplyByScalar(m1, 2));

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Asli: " + Arrays.toString(numbers));
        System.out.println("Sorted: " + Arrays.toString(sortArray(numbers.clone())));
        System.out.println("Reversed: " + Arrays.toString(reverseArray(numbers.clone())));
        System.out.println("Min & Max: " + Arrays.toString(findMinMax(numbers)));

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Asli: " + Arrays.toString(data));
        Arrays.sort(data);
        System.out.println("Sorted: " + Arrays.toString(data));
        System.out.println("Cari 8: index " + Arrays.binarySearch(data, 8));
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("Filled: " + Arrays.toString(filled));
        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy diperbesar: " + Arrays.toString(copy));
        System.out.println("Equals? " + Arrays.equals(data, filled));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");
        int[][][] cube = new int[2][3][4];
        int counter = 1;
        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    cube[i][j][k] = counter++;
                }
            }
        }
        for (int i = 0; i < cube.length; i++) {
            System.out.println("Layer " + i + ":");
            displayMatrix(cube[i]);
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 8: Sistem nilai mahasiswa
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] grades = new int[namaMahasiswa.length][mataKuliah.length];
        fillRandomGrades(grades, 60, 100);

        System.out.printf("%-10s", "Nama");
        for (String mk : mataKuliah) {
            System.out.printf("%-10s", mk);
        }
        System.out.printf("%-10s%n", "Rata2");

        double[] avgMataKuliah = new double[mataKuliah.length];
        int topIndex = 0;
        double topAvg = 0;

        for (int i = 0; i < namaMahasiswa.length; i++) {
            System.out.printf("%-10s", namaMahasiswa[i]);
            double avg = calculateAverage(grades[i]);
            for (int j = 0; j < mataKuliah.length; j++) {
                System.out.printf("%-10d", grades[i][j]);
                avgMataKuliah[j] += grades[i][j];
            }
            System.out.printf("%-10.2f%n", avg);
            if (avg > topAvg) {
                topAvg = avg;
                topIndex = i;
            }
        }

        System.out.printf("%-10s", "Avg MK");
        for (int j = 0; j < mataKuliah.length; j++) {
            System.out.printf("%-10.2f", avgMataKuliah[j] / namaMahasiswa.length);
        }
        System.out.println();
        System.out.println("Mahasiswa terbaik: " + namaMahasiswa[topIndex] + " (rata2 " + topAvg + ")");

        // Latihan 9: Game Tic-Tac-Toe sederhana
        System.out.println("\nGame Tic-Tac-Toe:");
        char[][] ticTacToe = {
                {'X', 'O', 'X'},
                {'O', 'X', ' '},
                {' ', 'O', 'X'}
        };
        printBoard(ticTacToe);
        System.out.println("Pemenang: " + checkWinner(ticTacToe));
    }

    // ===== IMPLEMENTASI METHODS =====
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length, cols = matrix1[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int rows = matrix.length, cols = matrix[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    public static int[] sortArray(int[] arr) {
        Arrays.sort(arr);
        return arr;
    }

    public static int[] reverseArray(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        return arr;
    }

    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        return new int[]{min, max};
    }

    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    public static double calculateAverage(int[] values) {
        int sum = 0;
        for (int v : values) sum += v;
        return (double) sum / values.length;
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
                if (j < board[i].length - 1) System.out.print(" | ");
            }
            System.out.println();
            if (i < board.length - 1) System.out.println("---------");
        }
    }

    public static String checkWinner(char[][] board) {
        // Rows and cols
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2])
                return String.valueOf(board[i][0]);
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i])
                return String.valueOf(board[0][i]);
        }
        // Diagonals
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2])
            return String.valueOf(board[0][0]);
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0])
            return String.valueOf(board[0][2]);
        return "Tidak ada";
    }
}
