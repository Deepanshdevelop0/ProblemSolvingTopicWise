package LeetCode.DP.Subsequences;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Knight_Dialer {


/*

Note: N = input length (number of digits dialed), fixed 10 digits (0-9),
      and fixed 20 total knight-jump transitions across all 10 digits per step
      (2 + 2 + 2 + 2 + 3 + 0 + 3 + 2 + 2 + 2 = 20; at most 3 jumps per digit).

1. method : Recursion (Brute Force) — solve

TC : O(3^N)

i. The outer loop tries 10 starting digits (0 to 9) at depth 1.
ii. At each subsequent step up to depth N, solve makes at most 3 recursive calls
    (digits 4 and 6 have 3 moves; most digits have 2; digit 5 has 0).
iii. This creates a recursion tree of depth N - 1, giving an upper bound of
     O(10 x 3^(N - 1)) = O(3^N) (TLE for larger N).

SC : O(N)

i. Determined by the maximum recursion call stack depth (depth runs from 1 to N,
   so up to N stack frames).
ii. Fixed lookup array dialArr holds 20 constant integers -> O(1).

====================================================================

2. method : Optimized Memoization (Top-Down DP) — solveMemoized

TC : O(N)

i. Replaced dialMap with dialArr to remove HashMap hashing and Integer boxing overhead.
ii. All 10 starting digits share a single dp[10][N] table (initialized with -1 so
    zero-way results or multiples of MOD are never recomputed).
iii. Two changing state variables: currDial (0 to 9 -> 10 values) and depth
     (1 to N - 1 -> N - 1 values; depth == N returns 1 before accessing dp).
     Total unique states = 10 x (N - 1).
iv. Initialization takes 10 x N operations. Each state is computed once and loops
    over dialArr[currDial] (at most 3 jumps, 20 total across all 10 digits per depth).
v. Overall: O(10N + 20 x (N - 1) + 10) = O(N).

SC : O(N)  [specifically O(10N) + O(N)]

i. 2D DP array dp[10][N] to cache results of all subproblems -> O(10N).
ii. Recursive call stack space up to depth N -> O(N).
iii. Fixed lookup array dialArr (20 ints) -> O(1).

====================================================================

3. method : Space Optimized Tabulation (Bottom-Up DP) — knightDialerTabulation

TC : O(N)

i. Base case fill: Arrays.fill(dp, 1) takes 10 operations (all length-1 sequences).
ii. Outer loop runs from i = 2 to N, giving (N - 1) iterations.
iii. Work inside each iteration (constant per step):
     - Allocating and zero-filling newDp takes 10 operations.
     - Digit loop (j = 0 to 9) runs 10 times.
     - Inner knight-jump loop (dialArr[j]) runs 20 times total across all 10 digits
       (using move symmetry so dialArr[j] also gives all incoming previous digits).
iv. Final sum loop over dp[0..9] takes 10 operations.
v. Overall: O(10 + (N - 1) x (10 + 10 + 20) + 10) = O(N).

SC : O(1)

i. Eliminates both the O(10N) 2D DP table and the O(N) recursion call stack.
ii. Only two fixed-size 1D rolling arrays of length 10 are alive at any moment:
    dp (previous length counts) and newDp (current length counts) -> 2 x 10 = 20 ints.
iii. Fixed lookup array dialArr (20 ints) and constant scalar variables
     (MOD, loop counters, count, lastDialled, res).
iv. Note: allocating new int[10] inside the loop hands (N - 1) short-lived arrays
    to Java garbage collection while peak live memory stays O(1); alternating
    between two pre-allocated arrays avoids that allocation churn.

*/
    private static final int MOD = 1_000_000_007;
    private static final int[][] dialArr = new int[][]
            {
                    {4, 6},    // 0
                    {6, 8},    // 1
                    {7, 9},    // 2
                    {4, 8},    // 3
                    {0, 3, 9},    // 4
                    {},    // 5
                    {0, 1, 7},    // 6
                    {2, 6},    // 7
                    {1, 3},    // 8
                    {2, 4},    // 9
            };


    public static void main(String[] args) {
        Knight_Dialer classObj = new Knight_Dialer();

        System.out.println(classObj.knightDialerTabulation(3131));
    }

    public int knightDialer(int n) {

        int res = 0;

        int[][] dp = new int[10][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        for (int i = 0; i <= 9; i++) {
            /* recursive method */
            // res = (res + solve(i, 1, n)) % MOD;

            /* memoization method */
            res = (res + solveMemoized(i, 1, n, dp)) % MOD;
        }

        return res;
    }

    public int solve(int currDial, int depth, int n) {
        if (depth == n) {
            return 1;
        }

        int count = 0;

        for (int nextDial : dialArr[currDial]) {
            count = (count + solve(nextDial, depth + 1, n)) % MOD;
        }

        return count;
    }

    public int solveMemoized(int currDial, int depth, int n, int[][] dp) {
        if (depth == n) {
            return 1;
        }
        if (dp[currDial][depth] != -1) {
            return dp[currDial][depth];
        }

        int count = 0;

        for (int nextDial : dialArr[currDial]) {
            count = (count + solveMemoized(nextDial, depth + 1, n, dp)) % MOD;
        }

        return dp[currDial][depth] = count;
    }

    public int knightDialerTabulation(int n) {

        int[] dp = new int[10];

        // filled with 1 at all possible sequence of size 1/iteration 1 from n iterations
        Arrays.fill(dp, 1);

        // start from iteration 2, as for iteration 1 all sequences ending with 0,1,2,...9 are filled
        for (int i = 2; i <= n; i++) {
            int[] newDp = new int[10];

            // append j (0-9) after all possible knight directions of each j
            for (int j = 0; j <= 9; j++) {

                int count = 0;

                // j apne saare lastDialled subsequences ke piche lagega
                // like j = 0 and lastDialled = [4 has 3 subsequences (0,3,9)] and lastDialled = [6 has 3 subsequences (0,1,7)]
                // So j will be appended in all subseq's of 4 and 6 and form newDp[j=0] = 3 + 3 = 6
                for (int lastDialled : dialArr[j]) {
                    count = (count + dp[lastDialled]) % MOD;
                }

                newDp[j] = count;
            }

            // update dp with the increasing iteration layer
            dp = newDp;
        }

        int res = 0;

        // sum all subsequences ended with 0-9 in dp
        for (int i : dp) {
            res = (res + i) % MOD;
        }

        return res;
    }


}
