package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class CompareNumbers {
    public static int comp(int a, int b) {
        if (a > b) {
            System.out.println("a is greter than b");
            return a;
        }
        System.out.println("b is greater than a");
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(CompareNumbers.comp(a, b));
    }
}


