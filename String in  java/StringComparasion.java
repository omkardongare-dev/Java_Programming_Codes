// String comparasion

import java.util.*;

public class StringComparasion {

    public static void main(String[] args) {
        String s1 = "omkar";
        String s2 = "omkar";
        String s3 = new String("omkar");

        if (s1 == s2) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }

        if (s1 == s3) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }

        if (s1.equals(s3)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
    }
}