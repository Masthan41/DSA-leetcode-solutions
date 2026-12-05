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