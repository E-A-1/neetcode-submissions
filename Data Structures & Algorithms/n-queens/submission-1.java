class Solution {
    Set<Integer> col = new HashSet<>();
    Set<Integer> posSet = new HashSet<>();
    Set<Integer> negSet = new HashSet<>();
    List<List<String>> res = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        for (int i = 0; i<n; i++) {
            for (int j = 0; j<n; j++) {
                board[i][j] = '.';
            }
        }

        backtrack(0, n, board);

        return res;
    }

    private void backtrack(int row, int n, char[][] board) {
        if (row == n) {
            List<String> copy = new ArrayList<>();
            for (char[] r: board) {
                copy.add(new String(r));
            }
            res.add(copy);
            return;
        }

        for (int c = 0; c<n; c++) {
            if (col.contains(c) || posSet.contains(row + c)
                || negSet.contains(row-c)) {
                    continue;
                }
            col.add(c);
            posSet.add(row+c);
            negSet.add(row-c);
            board[row][c] = 'Q';

            backtrack(row+1, n, board);
            col.remove(c);
            posSet.remove(row+c);
            negSet.remove(row-c);
            board[row][c] = '.';
        }
    }
}
