class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        long[] diff = new long[n - 1];
        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int maxLen = 2;

        for (int i = 0; i < n - 1; i++) {
            maxLen = Math.max(maxLen, left[i] + 1);
        }

        int ans = Math.min(n, maxLen + 1);

        for (int i = 1; i < n - 1; i++) {

            long d = (long) nums[i + 1] - nums[i - 1];

            if (d % 2 != 0) {
                continue;
            }

            d /= 2;

            int l = 0;
            int r = 0;

            if (i >= 2 && diff[i - 2] == d) {
                l = left[i - 2];
            }

            if (i + 1 < n - 1 && diff[i + 1] == d) {
                r = right[i + 1];
            }

            ans = Math.max(ans, l + r + 3);
        }

        return ans;
    }
}
