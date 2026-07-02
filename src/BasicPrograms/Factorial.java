package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class Factorial {
    public static int printFactorial(int n) {
        int factorial = 1;
        int i = n;
        while (i >= 1) {
            factorial *= i;
            --i;
        }
        return factorial;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = Factorial.printFactorial(n);
        System.out.println("FACTORIAL OF  " + n + "IS " + a);
    }
}


