package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class NumberCounter {
    public static void main(String[] args) {
        int choice;
        int positive = 0;
        int negative = 0;
        int zero = 0;
        Scanner sc = new Scanner(System.in);
        do {
            int n;
            if ((n = sc.nextInt()) > 0) {
                System.out.println("NUMBER IS POSITIVE");
                ++positive;
            } else if (n < 0) {
                System.out.println("NUMBER IS NEGATIVE");
                ++negative;
            } else {
                ++zero;
            }
            System.out.println("ENTER 1 FOR MORE INPUT OR ZERO FOR NO INPUTS");
        } while ((choice = sc.nextInt()) == 1);
        System.out.println("NO OF POSITIVES " + positive);
        System.out.println("NO OF NEGATIVES " + negative);
        System.out.println("NO OF ZERO " + zero);
    }
}


