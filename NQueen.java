
public class NQueen {

    static int N = 4;

    // ---------- CHECK SAFE ----------
    static boolean isSafe(int board[][], int row, int col) {

        // check column
        for (int i = 0; i < row; i++)
            if (board[i][col] == 1)
                return false;

        // check left diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1)
                return false;

        // check right diagonal
        for (int i = row, j = col; i >= 0 && j < N; i--, j++)
            if (board[i][j] == 1)
                return false;

        return true;
    }

    // ---------- SOLVE ----------
    static boolean solve(int board[][], int row) {

        if (row == N)
            return true;

        for (int col = 0; col < N; col++) {

            if (isSafe(board, row, col)) {

                board[row][col] = 1;

                if (solve(board, row + 1))
                    return true;

                // backtrack
                board[row][col] = 0;
            }
        }
        return false;
    }

    // ---------- PRINT ----------
    static void printBoard(int board[][]) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        int board[][] = new int[N][N];

        if (solve(board, 0)) {
            System.out.println("Solution:");
            printBoard(board);
        } else {
            System.out.println("No Solution");
        }
    }
}