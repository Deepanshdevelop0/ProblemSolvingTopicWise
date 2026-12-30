package LeetCode.Arrays.Miscellaneous;

public class Shifting_Letters_II {

    public static void main(String[] args) {
        Shifting_Letters_II classObj = new Shifting_Letters_II();

        String s = "abc";
        int[][] shifts = new int[][]{{0, 1, 0}, {1, 2, 1}, {0, 2, 1}};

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

        // fill ops where, ops[i] = required char shift per s[i] char
        for (int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int direction = (shift[2] == 0) ? -1 : shift[2];

            ops[start] = ops[start] + direction;
            ops[end+1] = ops[end+1] + (direction * -1);
        }

        // PreSum Calculation in ops
        for (int i = 1; i < ops.length; i++) {
            ops[i] += ops[i-1];
        }

        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < n; i++) {
            int currOps = ops[i];
            if (currOps == 0) continue;

            int sign = currOps < 0 ? -1 : 1;
            int opsRequired = Math.abs(currOps) % 26;
            opsRequired *= sign;

            if (sign == -1) {
                sb.setCharAt(i, (char) ('z' - opsRequired + 1));
            }
            else {
                sb.setCharAt(i, (char) ('a' + opsRequired));
            }
        }

        return sb.toString();
    }

}
