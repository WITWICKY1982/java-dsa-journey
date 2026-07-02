package Recursion;

/*
 * Decompiled with CFR 0.152.
 */
public class RecursiveFactorial {
    public static int fact(int a) {
        if (a == 0) {
            return 1;
        }
        return a * RecursiveFactorial.fact(a - 1);
    }

    public static void main(String[] args) {
        int a = 0;
        System.out.println(RecursiveFactorial.fact(a));
    }
}


