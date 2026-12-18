import java.util.*;

class Solution {

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    // Check whether the middle line is unnecessary
    boolean remove(Line a, Line b, Line c) {
        return (b.b - a.b) * (b.m - c.m)
             >= (c.b - b.b) * (a.m - b.m);
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        Arrays.fill(prev, INF);
        prev[0] = 0;

        long ans = INF;

        for (int m = 1; m <= n; m++) {

            Arrays.fill(curr, INF);

            Line[] deque = new Line[n + 1];
            int head = 0, tail = 0;

            for (int i = m; i <= n; i++) {

                int j = i - 1;

                if (prev[j] != INF) {

                    Line newLine = new Line(
                        -c[j],
                        prev[j]
                    );

                    while (tail - head >= 2 &&
                           remove(deque[tail - 2],
                                  deque[tail - 1],
                                  newLine)) {
                        tail--;
                    }

                    deque[tail++] = newLine;
                }

                long x = p[i] + (long) k * m;

                while (tail - head >= 2 &&
                       deque[head + 1].get(x)
                       <= deque[head].get(x)) {
                    head++;
                }

                if (head < tail) {
                    curr[i] =
                        x * c[i] + deque[head].get(x);
                }
            }

            ans = Math.min(ans, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return ans;
    }
}
