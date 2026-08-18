package matrixIntroduction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int matrixNumber = sc.nextInt();
        int[][] matrix = new int[matrixNumber][matrixNumber];

        for (int i=0; i<matrix.length; i++) {
            for (int j=0;j<matrix[i].length;j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Main diagonal:");
        for (int i=0;i<matrix.length;i++) {
            System.out.print(matrix[i][i] + " ");
        }
        System.out.println();

        int count = 0;
        for (int i = 0; i<matrix.length;i++) {
            for (int j=0;j<matrix[i].length;j++) {
                if (matrix[i][j] < 0) {
                    count++;
                }
            }
        }

        System.out.println();
        System.out.print("Negative numbers = " + count);

    }
}
