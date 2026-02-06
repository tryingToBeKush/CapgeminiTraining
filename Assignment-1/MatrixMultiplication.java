import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];

        // Input matrix A
        for(int i = 0; i < r1; i++) {
            for(int j = 0; j < c1; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // Input matrix B
        for(int i = 0; i < r2; i++) {
            for(int j = 0; j < c2; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        // Check if multiplication possible
        if(c1 != r2) {
            System.out.println("Matrix multiplication not possible");
            return;
        }

        int[][] C = new int[r1][c2];

        // Multiplication logic
        for(int i = 0; i < r1; i++) {
            for(int j = 0; j < c2; j++) {
                for(int k = 0; k < c1; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // Output result matrix
        for(int i = 0; i < r1; i++) {
            for(int j = 0; j < c2; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}
