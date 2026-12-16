// find the largest and smallest number in a given array

import java.util.*;

public class LargestAndSmallestNumberInArray {
    public static int largestnumber(int numbers[]) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            if (largest < numbers[i]) {
                largest = numbers[i];
            }
            if (smallest > numbers[i]) {
                smallest = numbers[i];
            }
        }
        System.out.println("smallest value are : " + smallest);
        return largest;
    }

    public static void main(String[] args) {
        int numbers[] = { 1, 2, 3, 4, 5, 6, 8, 9, 10 };
        System.out.println("largest value are : " + largestnumber(numbers));
    }
}