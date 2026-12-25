package LeetCode.Stacks.Problems;

import java.util.ArrayDeque;
import java.util.Deque;

public class Reverse_Substrings_Between_Each_Pair_of_Parentheses {


/*

Note: N = s.length() (up to 2000). Deeply nested pairs re-reverse inner
      characters up to O(N) times -> O(N^2) worst case for all three approaches.

1. method : Record + Depth-Count Stack Merge — reverseParentheses

TC : O(N^2)
i. Single scan over s; each ')' reverses and merges chunks of length up to O(N)
   across the two while loops (final merge is O(N)).

SC : O(N)
i. st, str, peekStr, and res hold at most N chars (peak live memory).
ii. Heavy GC churn from record/StringBuilder copies on each flush and merge
    (up to O(N^2) cumulative allocations).

====================================================================

2. method : Index Stack + Substring/Replace — reverseParenthesesOptimized

TC : O(N^2)
i. Single scan over s; each ')' runs substring + temp StringBuilder.reverse()
   + replace on a slice of length up to O(N).

SC : O(N)
i. sb (up to N chars) + stack (up to N/2 indices) -> O(N) peak live memory.
ii. Creates 3 throwaway objects per ')' (up to O(N^2) GC churn).

====================================================================

3. method : Index Stack + In-Place Reverse — reverseParenthesesOptimizedMore

TC : O(N^2)
i. Same worst-case nested reversals, but fastest in practice (no substring
   copies, StringBuilder conversions, or replace shifting).
ii. Note: O(N) is possible via Wormhole Teleportation (pre-pair brackets,
    then walk once jumping to pair[i] and flipping direction).

SC : O(N)
i. sb (up to N chars) + stack (up to N/2 indices).
ii. In-place reverse() uses O(1) variables -> zero per-')' heap allocations.

*/

    public static void main(String[] args) {
        Reverse_Substrings_Between_Each_Pair_of_Parentheses classObj = new Reverse_Substrings_Between_Each_Pair_of_Parentheses();
        String res = classObj.reverseParentheses("(u(love)i)");
        System.out.println("Res : " + res);

    }


    public String reverseParentheses(String s) {

        record StrWithOpenParenthesis(StringBuilder string, int openParenthesisCount) {
        }

        Deque<StrWithOpenParenthesis> st = new ArrayDeque<>();
        int openParenthesisCount = 0;
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {

                if (!str.isEmpty()) {
                    st.push(new StrWithOpenParenthesis(new StringBuilder(str), openParenthesisCount));
                    str.setLength(0);
                }

                openParenthesisCount++;
            } else if (ch == ')') {

                if (!str.isEmpty()) {
                    st.push(new StrWithOpenParenthesis(new StringBuilder(str), openParenthesisCount));
                    str.setLength(0);
                }

                // 2. Collect ALL chunks belonging to the current depth before reversing
                //    (handles cases like "(u(love)i)" where "uevol" and "i" share depth 1)
                StringBuilder peekStr = new StringBuilder();
                while (!st.isEmpty() && st.peek().openParenthesisCount == openParenthesisCount) {
                    StrWithOpenParenthesis curr = st.pop();
                    peekStr = curr.string.append(peekStr);
                }

                peekStr.reverse();

                // 3. Decrement the depth
                openParenthesisCount--;

                // 4. Merge with any earlier chunks at the outer level
                // in case of this "uevoli" will be popped out of stack an present in peekStr, so stack is empty
                while (!st.isEmpty() && st.peek().openParenthesisCount == openParenthesisCount) {
                    StrWithOpenParenthesis curr = st.pop();
                    peekStr = curr.string.append(peekStr);
                }

                // will add the peekStr to stack
                if (!peekStr.isEmpty()) {
                    st.push(new StrWithOpenParenthesis(peekStr, openParenthesisCount));
                }

            } else {
                str.append(ch);
            }
        }

        // 5. Flush trailing text outside parentheses (or when no parentheses exist)
        if (!str.isEmpty()) {
            st.push(new StrWithOpenParenthesis(new StringBuilder(str), openParenthesisCount));
        }

        // Merge remaining level-0 chunks in left-to-right order
        StringBuilder res = new StringBuilder();
        while (!st.isEmpty()) {
            res = st.pop().string.append(res);
        }

        return res.toString();
    }

    public String reverseParenthesesOptimized(String s) {

        Deque<Integer> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {
                stack.push(sb.length());
            }
            else if (ch == ')') {

                // prevOpenParethesesIndx
                int startIndx = stack.pop();
                String reverse = new StringBuilder(sb.substring(startIndx)).reverse().toString();
                sb.replace(startIndx, sb.length(), reverse);
            }
            else {
                sb.append(ch);
            }
        }


        return sb.toString();
    }

    public String reverseParenthesesOptimizedMore(String s) {

        Deque<Integer> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {
                stack.push(sb.length());
            }
            else if (ch == ')') {

                // prevOpenParethesesIndx
                int startIndx = stack.pop();
                // in-place reversal
                reverse(sb, startIndx, sb.length() - 1);
            }
            else {
                sb.append(ch);
            }
        }


        return sb.toString();
    }

    private void reverse(StringBuilder sb, int left, int right) {
        while (left < right) {
            char leftChar = sb.charAt(left);
            sb.setCharAt(left, sb.charAt(right));
            sb.setCharAt(right, leftChar);
            left++;
            right--;
        }
    }
}
