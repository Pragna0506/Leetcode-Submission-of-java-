class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        return count(grid, m, n, false)
             + count(grid, m, n, true);
    }

    private int count(int[][] grid, int m, int n, boolean inverse) {

        int[][] dp = new int[m][n];
        int total = 0;

        if (!inverse) {

            for (int i = m - 1; i >= 0; i--) {

                for (int j = 0; j < n; j++) {

                    if (grid[i][j] == 1) {

                        dp[i][j] = 1;

                        if (i + 1 < m && j > 0 && j + 1 < n) {

                            dp[i][j] += Math.min(
                                dp[i + 1][j - 1],
                                Math.min(
                                    dp[i + 1][j],
                                    dp[i + 1][j + 1]
                                )
                            );
                        }

                        total += dp[i][j] - 1;
                    }
                }
            }

        } else {

            for (int i = 0; i < m; i++) {

                for (int j = 0; j < n; j++) {

                    if (grid[i][j] == 1) {

                        dp[i][j] = 1;

                        if (i > 0 && j > 0 && j + 1 < n) {

                            dp[i][j] += Math.min(
                                dp[i - 1][j - 1],
                                Math.min(
                                    dp[i - 1][j],
                                    dp[i - 1][j + 1]
                                )
                            );
                        }

                        total += dp[i][j] - 1;
                    }
                }
            }
        }

        return total;
    }
}