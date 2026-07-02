package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class PowerCalculator {
    public static int power(int x, int n) {
        int p = 1;
        int i = 1;
        while (i <= n) {
            p *= x;
            ++i;
        }
        return p;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        System.out.println(PowerCalculator.power(x, n));
    }
}


