class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        int[][] dp = new int[n+1][minProfit+1];
        dp[0][0] = 1;
        int gl = group.length;

        for (int k = 0; k < gl; k++) {
            int p = profit[k];
            int g = group[k];

            for (int i = n - g; i >= 0; i--) {
                for (int j = 0; j <= minProfit; j++) {
                    if (dp[i][j] == 0) continue;
                    int pp = j + p;
                    if (pp > minProfit) pp = minProfit;
                    dp[i + g][pp] = (dp[i + g][pp] + dp[i][j]) % MOD;
                }
            }

        }

        int res = 0;
        for (int i = 0; i <= n; i++) {
            res = (res + dp[i][minProfit]) % MOD;
        }

        return res;
    }

    private static final int MOD = 1000_000_007; 
}