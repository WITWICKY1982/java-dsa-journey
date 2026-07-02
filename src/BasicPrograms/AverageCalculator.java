package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class AverageCalculator {
    public static int avg(int a, int b, int c) {
        return (a + b + c) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("AVERAGE OF NUMBERS ARE " + AverageCalculator.avg(a, b, c));
    }
}


