class LC3884_MatchingCharacter {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        LC3884_MatchingCharacter solution = new LC3884_MatchingCharacter();
        String s = "abca";
        int index = solution.firstMatchingIndex(s);
        System.out.println("First matching index: " + index); // Output: 0
    }
}
