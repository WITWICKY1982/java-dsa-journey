package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class SumOfOddNumbers {
    public static int oddsum(int n) {
        int sum = 0;
        int i = 0;
        while (i <= n) {
            if (i % 2 != 0) {
                sum += i;
            }
            ++i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(SumOfOddNumbers.oddsum(n));
    }
}


