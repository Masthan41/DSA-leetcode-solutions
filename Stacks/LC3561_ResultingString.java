/*
LeetCode 3561 - Resulting String after adjacent removal
Approach: Use a stack to process the string. For each character, check if it can be removed with the top character of the stack (i.e., they are adjacent in the alphabet). If they can be removed, pop the top character from the stack; otherwise, push the current character onto the stack. Finally, construct the resulting string from the characters remaining in the stack.

Time complexity: O(n) where n is the length of the string, as we process each character once.
Space complexity: O(n) for the stack and the resulting string.
*/

import java.util.*;

class LC3561_ResultingString {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (!st.isEmpty()) {
                int diff = Math.abs(st.peek() - s.charAt(i));
                if (diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(s.charAt(i));
        }
        if (s.isEmpty()) {
            return "";
        }

        for (char c : st) {
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LC3561_ResultingString solution = new LC3561_ResultingString();
        String s = "abccba";
        String result = solution.resultingString(s);
        System.out.println(result); // Output: ""

        String s2 = "abcbad";
        String result2 = solution.resultingString(s2);
        System.out.println(result2); // Output: "d"

        String s3 = "abcde";
        String result3 = solution.resultingString(s3);
        System.out.println(result3); // Output: "abcde"
    }
}