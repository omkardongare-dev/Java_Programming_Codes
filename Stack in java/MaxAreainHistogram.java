// Max Area in Histogram
// given an array of integers heights representing the histograms bar heigtht where the width of each bar is 1, return the area of the largest rectangle in the historical.
// heights = [2,1,5,6,2,3]

import java.util.Stack;

public class MaxAreainHistogram {

    public static int maxArea(int[] heights) {
        int n = heights.length;

        int[] nsr = new int[n]; // next smaller right
        int[] nsl = new int[n]; // next smaller left

        Stack<Integer> s = new Stack<>();

        // Next Smaller Right
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && heights[s.peek()] >= heights[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsr[i] = n;
            } else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }

        // clear stack
        s.clear();

        // Next Smaller Left
        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && heights[s.peek()] >= heights[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        // calculate max area
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = nsr[i] - nsl[i] - 1;
            int area = heights[i] * width;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int[] heights = { 2, 1, 5, 6, 2, 3 };
        System.out.println("Max Area = " + maxArea(heights));
    }
}
