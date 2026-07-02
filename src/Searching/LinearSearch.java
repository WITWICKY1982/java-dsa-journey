package Searching;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        int i = 0;
        while (i < 5) {
            arr[i] = sc.nextInt();
            ++i;
        }
        int x = sc.nextInt();
        int i2 = 0;
        while (i2 < arr.length) {
            if (arr[i2] == x) {
                System.out.println("ELEMENT  X FOUND AT " + i2);
            }
            ++i2;
        }
    }
}


