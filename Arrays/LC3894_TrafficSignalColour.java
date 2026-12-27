/* LeetCode 3894 - Traffic Signal Colour
Approach: Use simple conditional statements to determine the traffic signal color based on the timer value.
Time Complexity: O(1) as we are using constant time operations
Space Complexity: O(1) as we are using constant space for the output string
*/

class LC3894_TrafficSignalColour {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }

    public static void main(String[] args) {
        LC3894_TrafficSignalColour obj = new LC3894_TrafficSignalColour();
        System.out.println(obj.trafficSignal(0)); // Output: Green
        System.out.println(obj.trafficSignal(30)); // Output: Orange
        System.out.println(obj.trafficSignal(60)); // Output: Red
        System.out.println(obj.trafficSignal(100)); // Output: Invalid
    }
}
