
public class Knapsack01 {

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        int val[] = {60, 100, 120};
        int wt[] = {10, 20, 30};
        int W = 50;
        int n = val.length;

        int dp[][] = new int[n + 1][W + 1];

        // ---------- BUILD DP TABLE ----------
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {

                if (i == 0 || w == 0)
                    dp[i][w] = 0;

                else if (wt[i - 1] <= w)
                    dp[i][w] = Math.max(
                        val[i - 1] + dp[i - 1][w - wt[i - 1]],
                        dp[i - 1][w]
                    );

                else
                    dp[i][w] = dp[i - 1][w];
            }
        }

        // ---------- RESULT ----------
        System.out.println("Maximum Profit: " + dp[n][W]);

        // ---------- FIND SELECTED ITEMS ----------
        int w = W;
        System.out.println("\nSelected Items:");

        for (int i = n; i > 0 && w > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {
                System.out.println("Item " + i + 
                    " (Value=" + val[i-1] + ", Weight=" + wt[i-1] + ")");
                w -= wt[i - 1];
            }
        }
    }
}