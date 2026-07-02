package Matrix;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class MatrixSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];
        int i = 0;
        while (i < rows) {
            int j = 0;
            while (j < cols) {
                matrix[i][j] = sc.nextInt();
                ++j;
            }
            ++i;
        }
        int target = sc.nextInt();
        int i2 = 0;
        while (i2 < rows) {
            int j = 0;
            while (j < cols) {
                if (matrix[i2][j] == target) {
                    System.out.println("[" + i2 + " " + j + "]");
                }
                ++j;
            }
            ++i2;
        }
    }
}


