package Patterns;

/*
 * Decompiled with CFR 0.152.
 */
public class StarPattern {
    public static void main(String[] args) {
        int n = 5;
        int i = 1;
        while (i <= 5) {
            int j = 1;
            while (j <= n - i) {
                System.out.print(" ");
                ++j;
            }
            j = 1;
            while (j <= n) {
                System.out.print("*");
                ++j;
            }
            System.out.println();
            ++i;
        }
    }
}


