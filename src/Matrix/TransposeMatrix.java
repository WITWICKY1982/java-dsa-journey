package Matrix;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class TransposeMatrix {
    public static void main(String[] args) {
        int j;
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];
        int i = 0;
        while (i < rows) {
            j = 0;
            while (j < cols) {
                matrix[i][j] = sc.nextInt();
                ++j;
            }
            ++i;
        }
        i = 0;
        while (i < cols) {
            j = 0;
            while (j < rows) {
                System.out.print(matrix[j][i] + " ");
                ++j;
            }
            System.out.println();
            ++i;
        }
    }
}


