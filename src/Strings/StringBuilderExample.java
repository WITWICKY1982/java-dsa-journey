package Strings;

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Scanner;

public class StringBuilderExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String last = sc.nextLine();
        String fullName = name + " " + last;
        System.out.println(fullName);
        int i = 0;
        while (i < fullName.length()) {
            System.out.println(fullName.charAt(i));
            ++i;
        }
        if (name.compareTo(last) == -1) {
            System.out.println("LESSER");
        }
    }
}


