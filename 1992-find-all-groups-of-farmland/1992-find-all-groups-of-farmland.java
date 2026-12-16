
import java.util.*;

class Solution {

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int[] ans = dfs(land, i, j);

                    result.add(ans);
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private int[] dfs(int[][] land, int i, int j) {

        int r = i;
        int c = j;

        // Find bottom-right corner
        while (r + 1 < land.length && land[r + 1][j] == 1) {
            r++;
        }

        while (c + 1 < land[0].length && land[i][c + 1] == 1) {
            c++;
        }

        // Mark the entire rectangle as visited
        for (int x = i; x <= r; x++) {
            for (int y = j; y <= c; y++) {
                land[x][y] = 0;
            }
        }

        return new int[]{i, j, r, c};
    }
}
