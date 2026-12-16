// string functions

import java.util.*;

public class StringFunctions {
    public static String substring(String str, int si, int ei) {
        String substr = "";
        for (int i = si; i < ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }

    public static void main(String[] args) {
        // Substrings
        String str = "HelloWorld";
        System.out.println(substring(str, 0, 6));
        System.out.println(str.substring(0, 6));  // java in-built substring function
    }
}
