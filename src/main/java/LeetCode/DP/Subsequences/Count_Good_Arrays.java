package LeetCode.DP.Subsequences;

import java.util.Arrays;

public class Count_Good_Arrays {


/*

Note: N = nums.length (up to 10^5), M = max(nums[i]) (up to 100)

1. method : Recursion (Brute Force)

TC : O(M * 3^N)
i. The outer loop tries M starting values (1 to nums[0]) at index 0.
ii. At each subsequent index, you make at most 3 recursive calls (prev - 1, prev, prev + 1), creating a 3-way recursion tree of depth N - 1.

SC : O(N)
i. The space is determined by the recursion call stack (depth of the tree is N).

====================================================================

2. method : Memoization (Top-Down DP)

TC : O(N * M)
i. There are two changing variables in the state: indx (ranges from 0 to N - 1) and prev (ranges from 1 to M). The total number of unique states is N x M.
ii. Each state is calculated only once and checks at most 3 transitions (O(1) work), so total time is O(N * M).

SC : O(N * M) + O(N)
i. To store the 2D DP array `dp[N][102]` (initialized with -1 to avoid recomputing 0-way dead ends).
ii. Recursive call stack space of depth N (can cause StackOverflowError in Java when N = 10^5).

====================================================================

3. method : Tabulation (Bottom-Up DP)

TC : O(N * M)
i. Two nested loops: the outer loop runs across all N indices, and the inner loop runs for valid values v from 1 to nums[i] (at most M).
ii. Each cell `dp[i][v]` is filled once in O(1) time by summing `dp[i - 1][v - 1] + dp[i - 1][v] + dp[i - 1][v + 1]`.

SC : O(N * M)
i. We use a 2D array `dp[N][102]` to store results of all subproblems.
ii. No recursive stack space is used, avoiding StackOverflowError.

====================================================================

4. method : Space Optimized Tabulation (Bottom-Up DP)

TC : O(N * M)
i. Same nested loop structure as standard Tabulation (at most 10^5 * 100 = 10^7 operations).

SC : O(M) ~ O(1)
i. Instead of an entire 2D matrix, we only maintain two fixed-size 1D arrays of length 102: `dp` (counts ending at each value for index i - 1) and `nextDp` (fresh zero-initialized array for index i).
ii. Reference swapping (`dp = nextDp`) transitions between indices, reducing space from O(N * M) to 2 * 102 = O(1) auxiliary space.

*/

    public static void main(String[] args) {
        Count_Good_Arrays classObj = new Count_Good_Arrays();

        int[] nums = new int[]{1, 100, 3};
        int res = classObj.countGoodArraysTabulation(nums);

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

        // Agle index par sirf prev-1, prev, ya prev+1 rakh sakte hain (|diff| <= 1)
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


    /* Tabulation Method */
    public int countGoodArraysTabulation(int[] nums) {
        int[] dp = new int[102];
        int MOD = 1_000_000_007;

        // Base case (index 0): 1-length arrays [1], [2], ..., [nums[0]] sab valid hain
        for (int i = 1; i <= nums[0]; i++) {
            dp[i] = 1;
        }

        // Har index `i` ke liye pichle valid prefixes ko extend karo
        for (int i = 1; i < nums.length; i++) {

            int[] nextDp = new int[102];

            // Current index `i` par value `v` rakhna chahte hain:
            // "Index i par `v` kiske piche laga sakte hain?" -> sirf v-1, v, ya v+1 ke piche!
            // because allowed difference between adjacent elements is at most 1
            for (int v = 1; v <= nums[i]; v++) {

                // Rule of Sum: 3 alag non-overlapping buckets (v-1, v, v+1) se pull karke add karo
                // (long) cast taaki 3 * 10^9 add karne par int overflow na ho
                long ways = (long) dp[v - 1] + dp[v] + dp[v + 1];
                nextDp[v] = (int) (ways % MOD);
            }

            // Rolling array update: ab current step agle step ka "previous" ban gaya
            dp = nextDp;
        }

        // Final answer: last index par valid ending values (1..nums[n-1]) ke sabhi ways sum kar do
        long res = 0L;

        for (int v = 1; v <= nums[nums.length - 1]; v++) {
            res = (res + dp[v]) % MOD;
        }

        return (int) res;
    }

}
