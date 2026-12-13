package LeetCode.Greedy.Problems;

import java.util.Arrays;

public class Valid_Prefix_Sum_Rearrangement {

    public static void main(String[] args) {

        Valid_Prefix_Sum_Rearrangement classObj = new Valid_Prefix_Sum_Rearrangement();

        // Edge case 1: j must skip duplicate 4s to find 1
        int[] nums = new int[]{2, 4, 4, 1, 3};
        long k = 6;

        // Edge case 2: reversing fails because both ends have identical blocks ([1,1,1] and [2,2])
        int[] nums1 = new int[]{1, 1, 1, 2, 2};
        long k1 = 5;

        for (int i : classObj.rearrangeArray(nums1, k1)) {
            System.out.print(i + ", ");
        }
    }


    /**
     * Time: O(N) — at most two linear passes.
     * Space: O(1) extra space (modifies nums in-place).
     * --
     * Key insight: Since all nums[i] >= 1, prefix sums strictly increase and can hit k at most once.
     * Whenever sum + nums[i] == k, swapping nums[i] with any later distinct element fixes that index.
     */
    public int[] rearrangeArray(int[] nums, long k) {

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
