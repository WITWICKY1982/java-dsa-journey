package BasicPrograms;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class TablePrinter {
    public static void table(int a) {
        int i = 1;
        while (i <= 10) {
            System.out.println(a + " X " + i + " =" + a * i);
            ++i;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        TablePrinter.table(a);
    }
}


