class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Store prerequisites using bitmask
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            pre[v] |= (1 << u);
        }

        int size = 1 << n;

        long[] dp = new long[size];

        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int count = Integer.bitCount(mask);

            for (int i = 0; i < n; i++) {

                // Node already selected
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] +
                                  (long) score[i] * (count + 1);

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[size - 1];
    }
}