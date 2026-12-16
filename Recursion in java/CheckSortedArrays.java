// check if a given array is sorted or not

import java.util.*;

public class CheckSortedArrays {
    public static boolean SortedArray(int arr[], int i) {
        if (i == arr.length - 1) {
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        return SortedArray(arr, i + 1);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4 };
        System.out.println(SortedArray(arr, 0));
    }
}