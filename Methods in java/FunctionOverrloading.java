// function overrloading
// using parameters

import java.util.*;

public class FunctionOverrloading {

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(sum(24, 48));
        System.out.println(sum(24, 48, 74));
    }
}

/*
// using data types

import java.util.*;

public class Methods {

    public static int sum(int a, int b) {
        return a + b;
    }

    public static float sum(float a, float b, float c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(sum(24, 48));
        System.out.println(sum(24.5f, 48.67f, 74.64f));
    }
}
*/