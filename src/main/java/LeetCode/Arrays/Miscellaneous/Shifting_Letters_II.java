package LeetCode.Arrays.Miscellaneous;

public class Shifting_Letters_II {


/*

Brute Force Approach: Simulating each shift directly on the string
- Copies s into a StringBuilder and iterates through every [start, end, direction]
  query, updating each character in [start, end] one step at a time with 'a'/'z' wrapping.

TC : O(M * N) : M = shifts.length, N = s.length().
     Worst case: each of the M shifts spans the entire string of length N (causes TLE).

SC : O(N) : StringBuilder of size N to store and mutate the characters.

=======================================================================

Optimal Approach: Difference Array + Prefix Sum + Modular Arithmetic

- Pass 1 (O(M)): Record each range update [start, end] in O(1) using ops[start] += dir
  and ops[end + 1] -= dir (+1 for forward, -1 for backward).
- Pass 2 (O(N)): Compute in-place prefix sum on ops so ops[i] holds the net shifts for s[i].
- Pass 3 (O(N)): Normalize ops[i] into [0, 25] via ((ops[i] % 26) + 26) % 26, shift
  (s[i] - 'a') forward with % 26 wrap-around, and append to StringBuilder.

TC : O(M + N) : M = shifts.length, N = s.length().
     One pass over shifts (M) + two linear passes over the string/ops array (2N).

SC : O(N) : ops difference array of size N + 1 and StringBuilder of size N.

*/


    public static void main(String[] args) {
        Shifting_Letters_II classObj = new Shifting_Letters_II();

//        String s = "abc";
//        int[][] shifts = new int[][]{{0, 1, 0}, {1, 2, 1}, {0, 2, 1}};

        String s = "dztz";
        int[][] shifts = new int[][]{{0, 0, 0}, {1, 1, 1}};

        System.out.println(classObj.shiftingLettersOptimal(s, shifts));
    }

    /* Brute Force Approach */
    public String shiftingLetters(String s, int[][] shifts) {

        StringBuilder sb = new StringBuilder(s);

        for (int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int direction = (shift[2] == 0) ? -1 : shift[2];

            while (start <= end) {

                char newChar = sb.charAt(start);

                if (newChar == 'a' && direction == -1) newChar = 'z';
                else if (newChar == 'z' && direction == 1) newChar = 'a';
                else newChar = (char) (newChar + direction);

                sb.setCharAt(start, newChar);
                start++;
            }
        }

        return sb.toString();
    }

    /* Optimal Approach */
    public String shiftingLettersOptimal(String s, int[][] shifts) {
        int n = s.length();
        int[] ops = new int[n + 1];

        // 1. Difference array: record net shift (+1 forward, -1 backward) for [start, end]
        for (int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int direction = (shift[2] == 0) ? -1 : 1;

            ops[start] += direction;
            ops[end + 1] -= direction; // cancel the shift right after 'end'
        }

        // 2. Prefix sum: ops[i] now holds the total net shifts for s.charAt(i)
        for (int i = 1; i < n; i++) {
            ops[i] += ops[i-1];
        }

        // 3. Apply net shifts and wrap within 'a' - 'z'
        StringBuilder sb = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            // Normalize any negative/large shift into an equivalent forward shift in [0, 25]
            // Example: -2 -> (-2 % 26) = -2 -> (-2 + 26) = 24 -> (24 % 26) = 24
            int shift = ((ops[i] % 26) + 26) % 26;

            // Convert char to 0-based index (0-25), apply forward shift, wrap with % 26,
            // then add 'a' back to restore the ASCII lowercase letter
            // Example: 'y' (24) + shift 3 = 27 -> 27 % 26 = 1 -> 'a' + 1 = 'b'
            char newChar = (char) ('a' + (s.charAt(i) - 'a' + shift) % 26);
            sb.append(newChar);
        }

        return sb.toString();
    }



}
