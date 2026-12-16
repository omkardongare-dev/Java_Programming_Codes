// Activity Selection
// you are given a activities with their start and end times.
// select the maximum number of activities that can be performed by a single person, assuming that a person can only work on a single activity at a time.
// activities are sorted are according to end time.
// start = [1,3,0,5,8,5]   end = [2,4,6,7,9,9]

import java.util.*;

public class ActivitySelectionProblem {

    public static void main(String[] args) {

        int start[] = { 1, 3, 0, 5, 8, 5 };
        int end[] = { 2, 4, 6, 7, 9, 9 };
        int n = start.length;

        // We assume activities are sorted by end time.
        // If not sorted, we need to sort them by end times first

        System.out.println("Selected activities:");

        int lastEnd = 0; // end time of last selected activity

        for (int i = 0; i < n; i++) {
            if (start[i] >= lastEnd) {
                System.out.println("Activity " + i + " [start=" + start[i] + ", end=" + end[i] + "]");
                lastEnd = end[i];
            }
        }
    }
}
