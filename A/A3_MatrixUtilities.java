import java.util.*;
public class A3_MatrixUtilities {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrix = new int[3][3];

        System.out.println("Enter 3x3 matrix elements:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int boundarySum = 0;
        int mainDiagonalSum = 0;
        int antiDiagonalSum = 0;

        System.out.print("Boundary Elements: ");
        for (int j = 0; j < 3; j++) {
            System.out.print(matrix[0][j] + " ");
            boundarySum += matrix[0][j];
        }

        for (int i = 1; i < 3; i++) {
            System.out.print(matrix[i][2] + " ");
            boundarySum += matrix[i][2];
        }

        for (int j = 1; j >= 0; j--) {
            System.out.print(matrix[2][j] + " ");
            boundarySum += matrix[2][j];
        }

        for (int i = 1; i >= 1; i--) {
            System.out.print(matrix[i][0] + " ");
            boundarySum += matrix[i][0];
        }

        for (int i = 0; i < 3; i++) {
            mainDiagonalSum += matrix[i][i];
            antiDiagonalSum += matrix[i][2 - i];
        }

        boolean symmetric = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    symmetric = false;
                    break;
                }
            }
        }

        System.out.println();
        System.out.println("Boundary Sum: " + boundarySum);
        System.out.println("Main Diagonal Sum: " + mainDiagonalSum);
        System.out.println("Anti Diagonal Sum: " + antiDiagonalSum);
        System.out.println("Symmetric: " + (symmetric ? "Yes" : "No"));
    }
}
