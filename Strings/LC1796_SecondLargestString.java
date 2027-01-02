/*
LeetCode 1796 - Second Largest Digit in a String
Approach: Iterate through the string and keep track of the largest and second largest digits.
Time Complexity: O(n) as we traverse the string once.
Space Complexity: O(1) as we use a constant amount of space for variables.
*/

class LC1796_SecondLargestString {
    public int secondHighest(String s) {
        int n = s.length();
        int largest = -1, second = -1;
        for (int i = 0; i < n; i++) {
            if (Character.isDigit(s.charAt(i))) {
                int num = Character.getNumericValue(s.charAt(i));
                if (num > largest) {
                    second = largest;
                    largest = num;
                } else if (num > second && num < largest) {
                    second = num;
                }
            }
        }
        return second;
    }

    public static void main(String[] args) {
        LC1796_SecondLargestString obj = new LC1796_SecondLargestString();
        String s = "dfa12321afd";
        System.out.println(obj.secondHighest(s)); // Output: 2
    }
}
