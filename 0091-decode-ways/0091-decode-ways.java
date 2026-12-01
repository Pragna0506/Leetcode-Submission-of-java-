
class Solution {
    public int numDecodings(String s) {

        int n = s.length();

        // Create a DP array
        int[] dp = new int[n + 1];

        // Empty string has one way
        dp[0] = 1;

        // If first character is not zero
        dp[1] = s.charAt(0) == '0' ? 0 : 1;

        for (int i = 2; i <= n; i++) {

            // Check one-digit number
            int oneDigit = s.charAt(i - 1) - '0';

            if (oneDigit >= 1 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }

            // Check two-digit number
            int twoDigit = (s.charAt(i - 2) - '0') * 10
                         + (s.charAt(i - 1) - '0');

            if (twoDigit >= 10 && twoDigit <= 26) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }
}
