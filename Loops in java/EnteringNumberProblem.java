// keep entering number till user enter a number multiple of three

import java.util.*;

public class EnteringNumberProblem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Enter your number");
            int n = sc.nextInt();

            if (n % 10 == 0) {
                break;
            }
            System.out.println(n);
        } while (true);
    }
}
    