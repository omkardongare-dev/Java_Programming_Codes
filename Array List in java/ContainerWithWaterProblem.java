// Container with most water
// for given n lines on x-axes, use 2 lines to form a container such that it hold maximim water.
// height = [1,8,6,2,5,4,8,3,7]

import java.util.ArrayList;

public class ContainerWithWaterProblem {

    public static int maxWater(int height[]) {    // O(n)

        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {

            int width = right - left;
            int currWater = Math.min(height[left], height[right]) * width;

            maxWater = Math.max(maxWater, currWater);

            // move smaller height pointer
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {

        int height[] = {1,8,6,2,5,4,8,3,7};

        System.out.println("Maximum water = " + maxWater(height));
    }
}
