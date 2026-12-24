package LeetCode.Stacks.Problems;

import java.util.ArrayDeque;
import java.util.Deque;

public class Reverse_Substrings_Between_Each_Pair_of_Parentheses {

    public static void main(String[] args) {

    }


    public String reverseParentheses(String s) {

        record StrWithOpenParenthesis(StringBuilder string, int openParenthesisCount) {}

        Deque<StrWithOpenParenthesis> st = new ArrayDeque<>();
        int openParenthesisCount = 0;
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {
                openParenthesisCount++;
                if (!str.isEmpty()) st.push(new StrWithOpenParenthesis(str, openParenthesisCount));
                str.setLength(0);
            }
            else if (ch == ')') {

                StrWithOpenParenthesis curr = st.pop();
                StringBuilder peekStr = curr.string.reverse();
                int openCount = openParenthesisCount - 1;

                while (!st.isEmpty() && st.peek().openParenthesisCount == openCount) {
                    StrWithOpenParenthesis peek = st.pop();
                    peekStr = peek.string.append(peekStr);
                }

                st.push(new StrWithOpenParenthesis(peekStr, openCount));
            }
            else {
                str.append(ch);
            }
        }

        return st.peek().string.toString();
    }

}
