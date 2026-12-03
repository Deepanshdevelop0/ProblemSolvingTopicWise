package LeetCode.Stacks.Problems;

import java.util.*;

public class Largest_Rectangle_in_Histogram {

    public static void main(String[] args) {
        Largest_Rectangle_in_Histogram classObj = new Largest_Rectangle_in_Histogram();
        int res = classObj.largestRectangleAreaMostOptimal(new int[]{2, 1, 5, 6, 2, 3});
        System.out.println(res);

        int res1 = classObj.largestRectangleAreaMostOptimal(new int[]{4, 2, 0, 3, 2, 5});
        System.out.println(res1);

        int res2 = classObj.largestRectangleAreaMostOptimal(new int[]{4, 1, 5, 2, 0, 3, 2, 5});
        System.out.println(res1);

    }

    // TC : O(N^2)
    public int largestRectangleAreaWorst(int[] heights) {

        int n = heights.length;
        int maxArea = 0;

        // Treat each bar as the shortest bar of a candidate rectangle
        for (int i = 0; i < n; i++) {
            int currHeight = heights[i];

            // Expand left to find nearest shorter bar (left wall; -1 means extends to index 0)
            int left = i - 1;
            while (left >= 0 && heights[left] >= currHeight) {
                left--;
            }

            // Expand right to find nearest shorter bar (right wall; n means extends to end of array)
            int right = i + 1;
            while (right < n && heights[right] >= currHeight) {
                right++;
            }

            // Calculate max area using exclusive boundaries (exclude both left and right walls)
            maxArea = Math.max(maxArea, currHeight * (right - left - 1));
        }

        return maxArea;
    }

    public int largestRectangleAreaMultiPass(int[] heights) {

        int n = heights.length;
        int[] left = new int[n]; // Index of nearest shorter bar to the left
        int[] right = new int[n]; // Index of nearest shorter bar to the right
        Stack<Integer> stack = new Stack<>();

        // Pass 1: Find Previous Smaller Element (left wall) for each bar
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            left[i] = (stack.isEmpty()) ? -1 : stack.peek(); // -1 means extends to index 0
            stack.push(i);
        }

        stack.clear();

        // Pass 2: Find Next Smaller Element (right wall) for each bar
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            right[i] = (stack.isEmpty()) ? n : stack.peek(); // n means extends to end of array
            stack.push(i);
        }

        // Pass 3 : Calculate max area using exclusive boundaries
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = right[i] - left[i] - 1; // exclude both left and right walls
            maxArea = Math.max(maxArea, heights[i] * width);
        }

        return maxArea;
    }


    // TC : O(N)
    public int largestRectangleAreaMostOptimal(int[] heights) {

        int largest = 0, n = heights.length;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {

            int currHeight = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() && currHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = (stack.isEmpty()) ? i : i - stack.peek() - 1;

                largest = Math.max(largest, height * width);
            }

            stack.push(i);
        }

        return largest;
    }

}
