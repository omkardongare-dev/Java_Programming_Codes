// print reverse of a number

import java.util.*;

public class ReverseANumbers {
    public static void main(String[] args) {
        int n = 10899;

        while (n > 0) {
            int lastdigit = n % 10;
            System.out.print(lastdigit);
            n = n / 10;
        }
        System.out.println();
    }
}

/*
// reverse the given number

    import java.util.*;

    public class loops {
    
        public static void main(String[] args) {
            int n = 10393;
            int rev = 0;

            while (n > 0) {
                int lastdigit = n % 10;
                rev = (rev * 10) + lastdigit;
                n = n /10;
            }
            System.out.println(rev);
        }
    }
*/