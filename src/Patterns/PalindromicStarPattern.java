package Patterns;

/*
 * Decompiled with CFR 0.152.
 */
public class PalindromicStarPattern {
    public static void main(String[] args) {
        int n = 5;
        int i = 1;
        while (i <= n) {
            int j = 1;
            while (j <= n - i) {
                System.out.print(" ");
                ++j;
            }
            j = i;
            while (j >= 1) {
                System.out.print(j);
                --j;
            }
            j = 2;
            while (j <= i) {
                System.out.print(j);
                ++j;
            }
            System.out.println();
            ++i;
        }
    }
}


