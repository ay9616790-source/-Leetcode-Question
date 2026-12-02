class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = ages.length;

        int[][] pair = new int[n][2];

        for (int i = 0; i < n; i++) {
            pair[i][0] = ages[i];
            pair[i][1] = scores[i];
        }

        Arrays.sort(pair, (a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            }
            return a[0] - b[0];
        });

        int[][] dp = new int[n][n + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(0, -1, pair, dp);
    }

    int solve(int i, int prev, int[][] pair, int[][] dp) {
        int n = pair.length;

        if (i == n) {
            return 0;
        }

        if (dp[i][prev + 1] != -1) {
            return dp[i][prev + 1];
        }
       

        int take = 0;

        if (prev == -1 || pair[i][1] >= pair[prev][1]) {
            take = pair[i][1] + solve(i + 1, i, pair, dp);
        }
         int skip = solve(i + 1, prev, pair, dp);

        return dp[i][prev + 1] = Math.max(take, skip);
    }
}