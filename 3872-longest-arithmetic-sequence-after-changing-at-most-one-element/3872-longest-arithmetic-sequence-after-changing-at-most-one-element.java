
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        // Consecutive equal differences from left
        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Consecutive equal differences from right
        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Longest arithmetic subarray without modification
        int best = 1;

        for (int i = 0; i < n - 1; i++) {
            best = Math.max(best, left[i] + 1);
        }

        // One replacement can extend an existing sequence
        best = Math.min(n, best + 1);

        // Try changing every interior element
        for (int i = 1; i < n - 1; i++) {

            int sum = nums[i - 1] + nums[i + 1];

            // Replacement must be an integer
            if (sum % 2 != 0) {
                continue;
            }

            int d = sum / 2 - nums[i - 1];

            int l = 0;
            int r = 0;

            // Matching arithmetic sequence on the left
            if (i >= 2 && diff[i - 2] == d) {
                l = left[i - 2];
            }

            // Matching arithmetic sequence on the right
            if (i + 1 < n - 1 && diff[i + 1] == d) {
                r = right[i + 1];
            }

            best = Math.max(best, l + r + 3);
        }

        return best;
    }
}
