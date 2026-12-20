package LeetCode.DP.DP_2D;

import java.util.Arrays;

public class Count_Good_Arrays {

    public static void main(String[] args) {
        Count_Good_Arrays classObj = new Count_Good_Arrays();

        int[] nums = new int[]{1, 100, 3};
        int res = classObj.countGoodArraysMemoized(nums);

        System.out.println(res);
    }


    public int MOD = 1_000_000_007;


    /* Recursive Method */
    public int countGoodArraysRecursive(int[] nums) {
        long res = 0;

        for (int i = 1; i <= nums[0]; i++) {
            res = (res + solveRecursive(1, i, nums)) % MOD;
        }

        return (int) res;
    }

    public long solveRecursive(int indx, int prev, int[] nums) {
        if (indx == nums.length) {
            return 1;
        }

        int currElement = nums[indx];
        long res = 0;

        for (int j = prev - 1; j <= prev + 1; j++) {
            if (j >= 1 && j <= currElement) {
                res = (res + solveRecursive(indx + 1, j, nums)) % MOD;
            }
        }

        return res;
    }

    /* Memoization Method */
    public int[][] dp = new int[102][102];

    public int countGoodArraysMemoized(int[] nums) {

        long res = 0;

        for (int[] arr : dp) {
            Arrays.fill(arr, -1);
        }

        for (int i = 1; i <= nums[0]; i++) {
            res = (res + solveMemoized(1, i, nums)) % MOD;
        }

        return (int) res;
    }

    public int solveMemoized(int indx, int prev, int[] nums) {
        if (indx == nums.length) {
            return 1;
        }
        if (dp[indx][prev] != -1) {
            return dp[indx][prev];
        }

        int currElement = nums[indx];
        long res = 0;

        for (int i = prev - 1; i <= prev + 1; i++) {
            if (i >= 1 && i <= currElement) {
                res = (res + solveMemoized(indx + 1, i, nums)) % MOD;
            }
        }

        return dp[indx][prev] = (int) res;
    }

}
