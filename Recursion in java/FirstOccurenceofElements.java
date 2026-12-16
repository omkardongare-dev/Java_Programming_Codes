// WAF to find the first occurence of an element in an array

import java.util.*;

public class FirstOccurenceofElements {
    public static int firstOccurence(int arr[], int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return firstOccurence(arr, key, i + 1);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println(firstOccurence(arr, 6, 0));
    }
}