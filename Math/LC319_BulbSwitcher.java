/*
LeetCode 319 - Bulb Switcher
Approach: The number of bulbs that are on after n rounds is equal to the square root of n.
Time Complexity: O(1) since we are using a built-in function.
Space Complexity: O(1) since we are using a constant amount of space.
*/

class LC319_BulbSwitcher {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }

    public static void main(String[] args) {
        LC319_BulbSwitcher solution = new LC319_BulbSwitcher();
        int n = 10; // Example input
        int result = solution.bulbSwitch(n);
        System.out.println("Number of bulbs that are on after " + n + " rounds: " + result);

        int n2 = 25; // Another example input
        int result2 = solution.bulbSwitch(n2);
        System.out.println("Number of bulbs that are on after " + n2 + " rounds: " + result2);

        int n3 = 100; // Another example input
        int result3 = solution.bulbSwitch(n3);
        System.out.println("Number of bulbs that are on after " + n3 + " rounds: " + result3);
    }
}
