package Strings;

/*
 * Decompiled with CFR 0.152.
 */
public class StringExample {
    public static void main(String[] args) {
        String d = "DHRUV";
        String la = "DHRUV";
        String full = d + " " + la;
        System.out.println(full);
        System.out.println(full.length());
        int i = 0;
        while (i < full.length()) {
            System.out.println(full.charAt(i));
            ++i;
        }
        if (d.compareTo(la) == 0) {
            System.out.println("SAME");
        }
    }
}


