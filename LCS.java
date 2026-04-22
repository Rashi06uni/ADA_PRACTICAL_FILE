
public class LCS{

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        String s1 = "ABCBDAB";
        String s2 = "BDCAB";

        int m = s1.length();
        int n = s2.length();

        int dp[][] = new int[m + 1][n + 1];

        // ---------- BUILD DP TABLE ----------
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + 1;

                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        // ---------- LENGTH ----------
        System.out.println("Length of LCS: " + dp[m][n]);

        // ---------- FIND SEQUENCE ----------
        int i = m, j = n;
        String lcs = "";

        while (i > 0 && j > 0) {

            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs = s1.charAt(i - 1) + lcs;
                i--;
                j--;
            }
            else if (dp[i - 1][j] > dp[i][j - 1])
                i--;
            else
                j--;
        }

        System.out.println("LCS Sequence: " + lcs);
    }
}