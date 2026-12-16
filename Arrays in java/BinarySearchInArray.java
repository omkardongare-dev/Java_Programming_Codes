// Binary search in array

import java.util.*;

public class BinarySearchInArray {
    public static int binarysearch(int numbers[], int key) {
        int start = 0, end = numbers.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            // comparisons
            if (numbers[mid] == key) { // found
                return mid;
            }
            // right
            if (numbers[mid] < key) {
                start = mid + 1;
            } else { // left
                end = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int numbers[] = { 2, 4, 6, 8, 10, 12, 14, 16, 18, 20 };
        int key = 2;

        System.out.println("index for key is : " + binarysearch(numbers, key));
    }
}