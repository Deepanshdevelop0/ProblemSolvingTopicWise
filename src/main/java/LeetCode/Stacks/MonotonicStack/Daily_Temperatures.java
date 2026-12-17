package LeetCode.Stacks.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Daily_Temperatures {

    /**
     * 1. Brute Force Approach (Rightward Linear Scan):
     * - Idea: For each day i, scan right until finding the first day with a strictly warmer temperature (> temperatures[i]).
     * - Time: O(N^2) — worst case when temperatures are in non-increasing order (no warmer day found).
     * - Space: O(1) extra space (excluding the output array).
     *
     * -----------------------------------------------
     *
     * 2. Optimal Approach (Right-to-Left Monotonic Decreasing Stack):
     * - Key Insight: Traverse right-to-left storing indices of potential warmer days.
     *   Pop all days with temperature <= temperatures[i] (they can never be the next warmer day for anything further left).
     *   If the stack is non-empty, st.peek() - i is the wait time; then push i.
     * - Time: O(N) — each index is pushed once and popped at most once.
     * - Space: O(N) — worst case when temperatures are strictly increasing (no pops occur).
     */

    public static void main(String[] args) {
        Daily_Temperatures classObj = new Daily_Temperatures();

        int[] temperatures = new int[]{73, 74, 75, 71, 69, 72, 76, 73};

        int[] res = classObj.dailyTemperaturesOptimal(temperatures);

        for (int i : res) {
            System.out.print(i + ", ");
        }

    }

    /* Brute Force Approach */
    public int[] dailyTemperaturesBruteForce(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];

        for (int i = 0; i < n; i++) {

            int currTemp = temperatures[i];
            int indx = i+1;

            while (indx < n && temperatures[indx] <= currTemp) {
                indx++;
            }

            res[i] = (indx < n) ? indx - i : 0;
        }

        return res;
    }

    public int[] dailyTemperaturesOptimal(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];

        record TempOnDaySet(int temperature, int day){};
        Deque<TempOnDaySet> st = new ArrayDeque<>();

        for (int i = n-1; i >= 0; i--) {
            int currTemp = temperatures[i];
            int dayDiff = 0;

            while (!st.isEmpty() && st.peek().temperature() <= currTemp) {
                st.pop();
            }

            if (!st.isEmpty()) {
                int day = st.peek().day();
                dayDiff = day - i;
            }

            res[i] = dayDiff;
            st.push(new TempOnDaySet(temperatures[i], i));
        }

        return res;
    }

}
