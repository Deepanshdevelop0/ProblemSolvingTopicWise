package LeetCode.Stacks.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Largest_Rectangle_in_Histogram {

    public static void main(String[] args) {

        Largest_Rectangle_in_Histogram classObj = new Largest_Rectangle_in_Histogram();

        int[] heights = new int[]{2, 1, 5, 6, 2, 3};

        System.out.println("res : " + classObj.largestRectangleAreaOptimized(heights));

    }

    public int largestRectangleArea(int[] heights) {
        int n = heights.length, largestSize = 0;

        for (int i = 0; i < n; i++) {

            int currHeight = heights[i];

            int leftIndx = i;
            int rightIndx = i;

            while (leftIndx-1 >= 0 && heights[leftIndx-1] >= currHeight) {
                leftIndx--;
            }

            while (rightIndx+1 < n && heights[rightIndx+1] >= currHeight) {
                rightIndx++;
            }

            int maxHeight = ((rightIndx - leftIndx) + 1) * currHeight;
            largestSize = Math.max(largestSize, maxHeight);
        }

        return largestSize;
    }

    public int largestRectangleAreaOptimized(int[] heights) {
        int n = heights.length;

        int[] prevSmaller = new int[n];
        int[] nextSmaller = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            prevSmaller[i] = (st.isEmpty()) ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        for (int i = n-1; i >= 0; i--) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            nextSmaller[i] = (st.isEmpty()) ? n : st.peek();
            st.push(i);
        }

        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            int width = nextSmaller[i] - prevSmaller[i] - 1;
            maxArea = Math.max(maxArea, heights[i] * width);
        }

        return maxArea;
    }

}
