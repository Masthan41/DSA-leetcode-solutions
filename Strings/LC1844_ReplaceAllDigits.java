/*
LeetCode 1844 - Replace All Digits in a String
Approach: Iterate through the string and replace each digit with the corresponding character.
Time Complexity: O(n) as we iterate through the string once
Space Complexity: O(n) for the StringBuilder used to build the result string
*/

class LC1844_ReplaceAllDigits {
    public char Replace(char ch, int x) {
        int ascii = (int) ch;
        return (char) (ascii + x);
    }

    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (i % 2 == 0) {
                sb.append(ch);
            } else {
                sb.append(Replace(s.charAt(i - 1), Character.getNumericValue(s.charAt(i))));
            }
        }
        return sb.toString();
    }

    public static void main(String[] a) {
        LC1844_ReplaceAllDigits obj = new LC1844_ReplaceAllDigits();
        String s = "a1c1e1";
        System.out.println(obj.replaceDigits(s));

        String s2 = "a1b2c3d4e";
        System.out.println(obj.replaceDigits(s2));
    }
}