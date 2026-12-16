// charAt() method in String

import java.util.*;

public class charAtMethodInString {
    public static void printletters(String str) {
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String firstName = "omkar";
        String lastName = "dongare";
        String fullname = firstName + " " + lastName;
        printletters(fullname);
    }
}