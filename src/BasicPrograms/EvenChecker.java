package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class EvenChecker {
    public static String eve(int a) {
        if (a % 2 == 0) {
            return "NUM IS EVEN";
        }
        return "NUM IS ODD";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(EvenChecker.eve(a));
    }
}


