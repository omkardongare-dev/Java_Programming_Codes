// check given number is prime or not

import java.util.*;

public class CheckPrimeNumber {

    public static boolean isPrime(int n) {
        boolean isPrime = true;
        for (int i = 2; i <= n - 1; i++) {
            if (n % i == 0) {
                isPrime = false;
                return isPrime;
            }
        }
        return isPrime;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(11));
        System.out.println(isPrime(846));
        System.out.println(isPrime(863));
        System.out.println(isPrime(115251));
    }
}

/*
// check given number is prime or not

import java.util.*;

public class Methods {

    public static boolean isPrime(int n) {

        if (n == 2) {
            return true;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isPrime(11));
        System.out.println(isPrime(846));
        System.out.println(isPrime(863));
        System.out.println(isPrime(115251));
    }
}

*/