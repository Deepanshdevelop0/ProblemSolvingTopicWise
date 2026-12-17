package LeetCode.Greedy.Problems;

import java.util.Arrays;

public class Valid_Prefix_Sum_Rearrangement {

    /**
     * 1. Brute Force Approach (Backtracking / Permutations):
     * - Idea: Try all permutations while tracking currSum; prune immediately if currSum + nums[i] == k.
     * - Time: O(N * N!) — up to N! recursive calls, each scanning all N elements (including used[i] checks).
     * - Space: O(N) — recursion stack depth N + used[] + res[] (reused across branches).
     *
     * -----------------------------------------------
     *
     * 2. Optimal Approach (Greedy In-Place Swap):
     * - Key Insight: Since nums[i] >= 1, prefix sums strictly increase and can hit k at most once.
     *   Whenever sum + nums[i] == k, swap nums[i] with any later distinct element (monotonic pointer j).
     *   If Pass 1 fails (identical suffix), swap any element != nums[n - 1] to the end and run Pass 2.
     * - Time: O(N) — at most two linear passes.
     * - Space: O(1) extra space (modifies nums in-place).
     */

    public static void main(String[] args) {

        Valid_Prefix_Sum_Rearrangement classObj = new Valid_Prefix_Sum_Rearrangement();

        // Edge case 1: j must skip duplicate 4s to find 1
        int[] nums = new int[]{2, 4, 4, 1, 3};
        long k = 6;

        // Edge case 2: reversing fails because both ends have identical blocks ([1,1,1] and [2,2])
        int[] nums1 = new int[]{1, 1, 1, 2, 2};
        long k1 = 5;

        // Edge case 3
        int[] nums2 = new int[]{1, 1, 1, 2};
        long k2 = 5;

        for (int i : classObj.rearrangeArray(nums2, k2)) {
            System.out.print(i + ", ");
        }
    }

    /* Brute Force Solution */
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        boolean[] used = new boolean[n];
        int[] res = new int[n];

        if (backtrack(nums, k, n, 0, 0L,  res, used)) {
            return res;
        }

        return new int[0];
    }

    private boolean backtrack(int[] nums, long k, int n, int indx, long currSum, int[] res, boolean[] used) {
        if (indx == n) {
            return true;
        }

        for (int i = 0; i < n; i++) {
            if (used[i]) continue;

            if (currSum + nums[i] == k) continue;

            used[i] = true;
            res[indx] = nums[i];

            if (backtrack(nums, k, n, indx+1, currSum + nums[i], res, used)) {
                return true;
            }

            used[i] = false;
        }

        return false;
    }


    /**
     * Optimal Solution
     * Time: O(N) — at most two linear passes.
     * Space: O(1) extra space (modifies nums in-place).
     * --
     * Key insight: Since all nums[i] >= 1, prefix sums strictly increase and can hit k at most once.
     * Whenever sum + nums[i] == k, swapping nums[i] with any later distinct element fixes that index.
     */
    public int[] rearrangeArrayOptimal(int[] nums, long k) {

        long sum = 0;
        int n = nums.length;

        for (int num : nums) {
            sum += num;
        }

        // The final prefix sum is always totalSum regardless of arrangement
        if (sum == k) return new int[0];

        // Pass 1: Try greedy in-place swaps
        if (validRearrangement(k, nums)) {
            return nums;
        }

        // Pass 1 only fails if the remaining suffix nums[i..n-1] is all identical.
        // Note: Reversing the array can still fail (e.g., [1,1,1,2,2], k = 5).
        // Instead, swap any element != nums[n - 1] into the last position so the last
        // two elements are distinct, breaking the identical suffix.
        int p = -1;
        for (int i = 0; i < n; i++) {
            if (nums[i] != nums[n - 1]) {
                p = i;
                break;
            }
        }

        // If no distinct element exists, all elements are equal and every order hits k
        if (p == -1) return new int[0];

        int temp = nums[p];
        nums[p] = nums[n - 1];
        nums[n - 1] = temp;

        // Pass 2: With nums[n - 1] distinct from the old suffix, greedy swaps will succeed
        if (validRearrangement(k, nums)) {
            return nums;
        }

        return new int[0];
    }

    public boolean validRearrangement(long k, int[] nums) {

        int j = 0, n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) {
            if (sum + nums[i] == k) {
                // Find the next element ahead of i that differs from nums[i]
                j = findNextToSwap(i, j, n, nums);
                if (j == n) {
                    return false; // Remaining suffix nums[i..n-1] is all identical
                }

                // Swap: if nums[j] > nums[i], sum jumps past k forever;
                // if nums[j] < nums[i], sum stays below k and we continue.
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
            sum += nums[i];
        }

        return true;
    }

    public int findNextToSwap(int i, int j, int n, int[] nums) {
        // Monotonic pointer keeps total search O(N) across the whole loop.
        // Safe because after any swap at i1 with j, everything in (i1..j] equals the old nums[i1].
        j = Math.max(j, i + 1);

        while (j < n && nums[i] == nums[j]) {
            j++;
        }

        return j;
    }


}
