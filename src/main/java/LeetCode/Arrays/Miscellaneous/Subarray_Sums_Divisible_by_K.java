package LeetCode.Arrays.Miscellaneous;

import java.util.HashMap;
import java.util.Map;

public class Subarray_Sums_Divisible_by_K {


/*

Problem: Subarray Sums Divisible by K (LeetCode 974)

=========================================================================

1. Brute Force Approach (subarraysDivByKBruteForce)
  - Fixes every start index i and expands j from i to n - 1, maintaining
    a running sum (long to avoid overflow) and counting whenever
    preSum % k == 0.

- Time Complexity : O(N^2) — checks all N * (N + 1) / 2 subarrays.
- Space Complexity: O(1)   — only constant extra variables.

=========================================================================

2. Optimal Approach: Prefix Sum + HashMap (subarraysDivByKOptimal)
  - Core Property: If prefix[j] % k == prefix[i] % k, the subarray
    (i, j] has a sum divisible by k.
  - Seed map with {0: 1} to count valid subarrays starting at index 0.
  - Normalize negative Java remainders into [0, k - 1] using
    ((preSum + nums[i]) % k + k) % k so equivalent remainders match.
  - At each index i, add map.getOrDefault(preSum, 0) to count (extends
    all prior matches + includes the new divisible chunk), then increment
    the remainder's frequency.

- Time Complexity : O(N)         — single pass with O(1) avg map ops.
- Space Complexity: O(min(N, K)) — at most K distinct remainders, and at
                    most N + 1 entries when N < K.

=========================================================================

3. Most Optimal Approach: Prefix Sum + Frequency Array (subarraysDivByKMostOptimal)
  - Same prefix-sum remainder logic as Approach 2, but replaces HashMap
    with a fixed-size int[k] array since normalized remainders are
    strictly in [0, k - 1].
  - Eliminates hashing overhead and Integer autoboxing in practice.
  - Note: Best when K is bounded (LeetCode 974: K <= 10^4); fall back to
    Approach 2 if K can be very large (e.g., 10^9).

- Time Complexity : O(N) — single pass with direct O(1) array indexing.
- Space Complexity: O(K) — frequency array of size k.

*/


    public static void main(String[] args) {
        Subarray_Sums_Divisible_by_K classObj = new Subarray_Sums_Divisible_by_K();

        int[] nums = new int[]{4, 5, 0, -2, -3, 1};
        int k = 5;

        int res = classObj.subarraysDivByKMostOptimal(nums, k);
        System.out.println("res : " + res);

    }

    public int subarraysDivByKBruteForce(int[] nums, int k) {
        int n = nums.length, count = 0;

        for (int i = 0; i < n; i++) {
            long preSum = 0;
            for (int j = i; j < n; j++) {
                preSum += nums[j];

                if (preSum % k == 0) count++;
            }
        }

        return count;
    }

    // Key idea: If two prefix sums have the same remainder mod k,
    // the subarray between them has a sum divisible by k.
    public int subarraysDivByKOptimal(int[] nums, int k) {
        int n = nums.length, preSum = 0;

        // Stores {remainder -> how many times this remainder has appeared so far}
        Map<Integer, Integer> map = new HashMap<>();

        // Base case: remainder 0 seen once before the array starts (empty prefix).
        // Handles valid subarrays starting at index 0 (e.g., prefix[i] % k == 0).
        map.put(0, 1);

        int count = 0;

        for (int i = 0; i < n; i++) {
            // Java's % keeps the negative sign (e.g., -1 % 5 = -1 instead of 4).
            // ((x % k) + k) % k wraps negative remainders into [0, k - 1]
            // so equivalent remainders (like -1 and 4 mod 5) land in the same bucket.
            preSum = ((preSum + nums[i]) % k + k) % k;

            // Every prior occurrence of this remainder marks a valid subarray ending at i
            // (extends all subarrays from the previous match + adds the new divisible chunk (curr element)).
            count += map.getOrDefault(preSum, 0);

            // Record current remainder for future elements to match against.
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }

        return count;
    }


    public int subarraysDivByKMostOptimal(int[] nums, int k) {
        int n = nums.length, preSum = 0;
        int[] map = new int[k];
        map[0] = 1;
        int count = 0;

        for (int i = 0; i < n; i++) {
            // as in ((2 + -3) % 5) = -1, whereas ((2 + -3) % 5 + 5) % 5 = 4, this now seems in range of k
            // now preSum is guaranteed to be in range of 0 - k-1
            preSum = ((preSum + nums[i]) % k + k) % k;
            count += map[preSum];
            map[preSum]++;
        }

        return count;
    }


}
