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
