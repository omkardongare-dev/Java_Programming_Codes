// time and space complexity

import java.util.*;

public class TimeandSpaceComplexity {

    // O(1) – Constant Time
    static void constantTimeExample() {
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println("O(1) Sum = " + sum);
    }

    // O(n) – Linear Time
    static void linearTimeExample(int n) {
        System.out.print("O(n): ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // O(n²) – Quadratic Time
    static void quadraticTimeExample(int n) {
        System.out.println("O(n²): ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // O(log n) – Binary Search
    static int binarySearch(int arr[], int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key)
                return mid;
            else if (key < arr[mid])
                high = mid - 1;
            else
                low = mid + 1;
        }
        return -1;
    }

    // O(n log n) – Merge Sort
    static void mergeSort(int arr[], int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    static void merge(int arr[], int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int L[] = new int[n1];
        int R[] = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j])
                arr[k++] = L[i++];
            else
                arr[k++] = R[j++];
        }

        while (i < n1)
            arr[k++] = L[i++];

        while (j < n2)
            arr[k++] = R[j++];
    }

    // O(2^n) – Recursive Fibonacci
    static int fibonacci(int n) {
        if (n <= 1)
            return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // O(1)
        constantTimeExample();

        // O(n)
        linearTimeExample(5);

        // O(n²)
        quadraticTimeExample(3);

        // O(log n)
        int arr[] = {2, 4, 6, 8, 10, 12};
        int key = 8;
        int result = binarySearch(arr, key);
        System.out.println("O(log n) Binary Search Index = " + result);

        // O(n log n)
        int mergeArr[] = {5, 2, 9, 1, 6};
        mergeSort(mergeArr, 0, mergeArr.length - 1);
        System.out.print("O(n log n) Merge Sort Result: ");
        for (int x : mergeArr)
            System.out.print(x + " ");
        System.out.println();

        // O(2^n)
        int n = 5;
        System.out.println("O(2^n) Fibonacci(" + n + ") = " + fibonacci(n));
    }
}
