
public class MCM {

    static int[][] m;
    static int[][] bracket;
    static int n;

    // Function to print optimal parenthesis
    static void printParenthesis(int i, int j) {
        if (i == j) {
            System.out.print("A" + i);
            return;
        }
        System.out.print("(");
        printParenthesis(i, bracket[i][j]);
        printParenthesis(bracket[i][j] + 1, j);
        System.out.print(")");
    }

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        int p[] = {10, 30, 5, 60}; // dimensions
        n = p.length - 1;

        m = new int[n + 1][n + 1];
        bracket = new int[n + 1][n + 1];

        // ---------- DP ----------
        for (int len = 2; len <= n; len++) {
            for (int i = 1; i <= n - len + 1; i++) {

                int j = i + len - 1;
                m[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {

                    int cost = m[i][k] + m[k + 1][j]
                            + p[i - 1] * p[k] * p[j];

                    if (cost < m[i][j]) {
                        m[i][j] = cost;
                        bracket[i][j] = k;
                    }
                }
            }
        }

        // ---------- OUTPUT ----------
        System.out.println("Minimum Multiplications: " + m[1][n]);

        System.out.print("Optimal Parenthesization: ");
        printParenthesis(1, n);
    }
}