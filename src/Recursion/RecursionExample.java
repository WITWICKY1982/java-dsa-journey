package Recursion;

/*
 * Decompiled with CFR 0.152.
 */
public class RecursionExample {
    public static int sum(int n) {
        if (n == 1) {
            return 1;
        }
        return n + RecursionExample.sum(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        RecursionExample.sum(5);
        System.out.println(RecursionExample.sum(n));
    }
}


