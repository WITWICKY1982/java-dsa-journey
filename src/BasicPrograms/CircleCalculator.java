package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class CircleCalculator {
    public static double circ(double r) {
        return 6.28 * r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextInt();
        System.out.println("CIRCUMFERENCE OF CIRCLE IS " + CircleCalculator.circ(r));
    }
}


