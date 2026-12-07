/*
LeetCode 2086 - Minimum Number of Food Buckets to Feed the Hamsters 
Approach: Iterate through the string and for each 'H', check if there is a '.' to its right or left to place a bucket. If neither is available, return -1. Otherwise, increment the count of buckets and skip the next two positions if a bucket is placed to the right.
Time Complexity: O(n) as we iterate through the string once.
Space Complexity: O(1) as we use a constant amount of space for variables.
*/

class LC2086_MinimumBuckets {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int count = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    i += 3;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    count++;
                    i += 1;
                } else {
                    return -1;
                }
            } else {
                i++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LC2086_MinimumBuckets solution = new LC2086_MinimumBuckets();
        System.out.println("Testing the minimumBuckets method:");
        String hamsters = "H..H";
        int result = solution.minimumBuckets(hamsters);
        System.out.println("Minimum buckets needed: " + result);
    }
}
