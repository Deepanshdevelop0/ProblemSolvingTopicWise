package LeetCode.Stacks.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Stack;

public class Number_of_Visible_People_in_a_Queue {


    /**
     * 1. Brute Force Approach (Rightward Linear Scan):
     * - Idea: For each person i, scan right tracking the max height seen so far (`last`).
     *   Count every shorter person taller than `last`, plus the first person taller than heights[i] (who blocks the rest).
     * - Time: O(N^2) — worst case when heights is strictly decreasing (no early blocker).
     * - Space: O(1) extra space (excluding the output array).
     *
     * -----------------------------------------------
     *
     * 2. Optimal Approach (Right-to-Left Monotonic Decreasing Stack):
     * - Key Insight: Traverse right-to-left maintaining a stack of still-visible people.
     *   Pop all people shorter than heights[i] (count each — heights[i] permanently blocks them from anyone further left).
     *   If the stack is still non-empty, count +1 for the first taller blocker on top, then push heights[i].
     * - Time: O(N) — each element is pushed once and popped at most once.
     * - Space: O(N) — worst case when heights is strictly increasing (no pops occur).
     */

    public static void main(String[] args) {

        Number_of_Visible_People_in_a_Queue classObj = new Number_of_Visible_People_in_a_Queue();

        int[] heights = new int[]{10, 6, 8, 5, 11, 9};

        int[] res = classObj.canSeePersonsCountOptimal(heights);

        for (int count : res) {
            System.out.print(count + ", ");
        }
    }

    /* Brute Force Approach */
    public int[] canSeePersonsCountBruteForce(int[] heights) {

        int n = heights.length;
        int[] res = new int[n];

        for (int i = 0; i < n; i++) {

            int currHeight = heights[i], last = 0;
            int indx = i+1, peopleCount = 0;

            while (indx < n && heights[indx] < currHeight) {
                if (heights[indx] > last) {
                    peopleCount++;
                    last = heights[indx];
                }
                indx++;
            }

            if (indx < n && heights[indx] > currHeight) {
                peopleCount++;
            }

            res[i] = peopleCount;
        }

        return res;
    }


    /* Optimal Approach */
    public int[] canSeePersonsCountOptimal(int[] heights) {
        int n = heights.length;
        int[] res = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n-1; i >= 0; i--) {

            int currHeight = heights[i];
            int peopleCount = 0;

            while (!st.isEmpty() && st.peek() < currHeight) {
                peopleCount++;
                st.pop();
            }

            if (!st.isEmpty()) {
                peopleCount++;
            }

            st.push(heights[i]);
            res[i] = peopleCount;
        }

        return res;
    }

}
