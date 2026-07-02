package Arrays;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

class ArrayPractice {
    ArrayPractice() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        int i = 0;
        while (i < size) {
            arr[i] = sc.nextInt();
            ++i;
        }
        i = 0;
        while (i < size) {
            System.out.println(arr[i]);
            ++i;
        }
    }
}


