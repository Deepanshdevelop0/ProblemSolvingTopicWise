package LeetCode.Arrays.Miscellaneous;

public class Minimum_Lights_to_Illuminate_a_Road {

/*

Problem: Minimum Lights to Illuminate a Road

=========================================================================

1. Brute Force Approach (minLights)
   - Marks every index in [i - lights[i], i + lights[i]] directly in a
     boolean array, then greedily covers remaining unlit positions.

   - Time Complexity : O(N^2) — worst case when all lights[i] ~ N.
   - Space Complexity: O(N)   — boolean array to track illuminated spots.

=========================================================================

2. Optimal Approach: Difference Array + Greedy (minLightsOptimal)
   - Pass 1 (O(N)): Record each bulb's range [left, right] in O(1) using
     diff[left]++ and diff[right + 1]--.
   - Pass 2 (O(N)): Compute in-place prefix sum on diff so diff[i] > 0
     indicates position i is already lit.
   - Pass 3 (O(N)): Scan left to right; on any unlit index i (diff[i] == 0),
     place a radius-1 bulb at i + 1 (covering i, i + 1, i + 2) and jump i += 3.

   - Time Complexity : O(N) — 3 linear passes (3N).
   - Space Complexity: O(N) — difference array of size N + 1.

*/

    public static void main(String[] args) {
        Minimum_Lights_to_Illuminate_a_Road classObj = new Minimum_Lights_to_Illuminate_a_Road();
        int res = classObj.minLightsOptimal(new int[]{0, 0, 0, 0});
        System.out.println("Res : " + res);
    }

    /* Brute Force */
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] workingBulbs = new boolean[n];

        // fill all the existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                workingBulbs[i] = true;
                fillWorkingBulbs(lights, workingBulbs, i);
            }
        }

        int additionalBulbs = 0;

        for (int i = 0; i < n; i++) {
            if (i <= n - 2 && !workingBulbs[i] && !workingBulbs[i + 1]) {
                additionalBulbs++;
                workingBulbs[i] = true;
                workingBulbs[i + 1] = true;
                if (i + 2 < n) {
                    workingBulbs[i + 2] = true;
                }
            } else if (!workingBulbs[i]) {
                additionalBulbs++;
                workingBulbs[i] = true;
            }
        }

        return additionalBulbs;
    }

    public void fillWorkingBulbs(int[] lights, boolean[] workingBulbs, int indx) {

        int v = lights[indx];

        for (int i = Math.max(0, indx - v); i < indx; i++) {
            workingBulbs[i] = true;
        }

        for (int i = indx + 1; i <= Math.min(lights.length - 1, indx + v); i++) {
            workingBulbs[i] = true;
        }

    }

    /* Optimal Approach */
    public int minLightsOptimal(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // fill the prefix array : diff
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        int additionalBulbs = 0;
        int i = 0;

        // place additional bulbs using greedy
        while (i < n) {
            if (diff[i] == 0) {
                additionalBulbs++;
                i += 3; // because we light up the i+1 bulb, to make the i and i+2 lit automatically. And then move to i+3
            }
            else {
                i++;
            }
        }

        return additionalBulbs;
    }


}
