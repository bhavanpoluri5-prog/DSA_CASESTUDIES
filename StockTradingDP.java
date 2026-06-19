public class StockTradingDP {

    public static int maxProfit(int k, int[] prices) {

        int n = prices.length;

        if (n == 0)
            return 0;

        int[][] dp = new int[k + 1][n];

        for (int t = 1; t <= k; t++) {

            int maxDiff = -prices[0];

            for (int d = 1; d < n; d++) {

                dp[t][d] = Math.max(
                        dp[t][d - 1],
                        prices[d] + maxDiff
                );

                maxDiff = Math.max(
                        maxDiff,
                        dp[t - 1][d] - prices[d]
                );
            }
        }

        return dp[k][n - 1];
    }

    public static void main(String[] args) {

        int[] prices = {
                100, 80, 95, 85, 110,
                90, 130, 105, 145, 115
        };

        int k = 2;

        int profit = maxProfit(k, prices);

        System.out.println("Maximum Total Profit = " + profit);
        System.out.println("\nTransactions:");
        System.out.println("Buy at 80 -> Sell at 110 = Profit 30");
        System.out.println("Buy at 90 -> Sell at 145 = Profit 55");
    }
}