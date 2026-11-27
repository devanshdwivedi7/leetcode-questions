class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxFactor = 0;
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
        }

        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] freeCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] > 0) {
                for (int mult = f; mult <= maxFactor; mult += f) {
                    freeCount[f] += freq[mult];
                }
                freeCount[f]--;
            }
        }

        int[] dp = new int[budget + 1];
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int firstGain = 1 + freeCount[factor];

            for (int b = budget; b >= price; b--) {
                dp[b] = Math.max(dp[b], dp[b - price] + firstGain);
            }
        }

        for (int[] item : items) {
            int price = item[1];
            for (int b = price; b <= budget; b++) {
                dp[b] = Math.max(dp[b], dp[b - price] + 1);
            }
        }

        int maxItems = 0;
        for (int b = 0; b <= budget; b++) {
            maxItems = Math.max(maxItems, dp[b]);
        }

        return maxItems;
    }
}