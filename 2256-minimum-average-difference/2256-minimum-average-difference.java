
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;

        // Calculate sum of the entire array
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDifference = Long.MAX_VALUE;
        int answer = 0;

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            // Sum of elements from index 0 to i
            leftSum += nums[i];

            // Average of left part
            long leftAverage = leftSum / (i + 1);

            // Sum and average of right part
            long rightSum = totalSum - leftSum;
            long rightAverage = 0;

            if (i != n - 1) {
                rightAverage = rightSum / (n - i - 1);
            }

            // Calculate absolute difference
            long difference = Math.abs(leftAverage - rightAverage);

            // Update answer only if difference is smaller
            if (difference < minDifference) {
                minDifference = difference;
                answer = i;
            }
        }

        return answer;
    }
}
