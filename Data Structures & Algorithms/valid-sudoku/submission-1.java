class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Each table tracks which digits we've seen in a row, column, or box.
        // For example, rows[0][6] is true if row 0 already contains '7'.
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char cell = board[row][col];

                // Empty cells have no digit to check.
                if (cell == '.') {
                    continue;
                }

                // Convert characters '1' through '9' to indices 0 through 8.
                int digitIndex = cell - '1';

                // Integer division groups indices 0–2, 3–5, and 6–8.
                // The boxes are numbered left to right, then top to bottom:
                // 0 1 2
                // 3 4 5
                // 6 7 8
                int boxIndex = (row / 3) * 3 + (col / 3);

                // A duplicate in any of the three groups makes the board invalid.
                if (rows[row][digitIndex]
                        || cols[col][digitIndex]
                        || boxes[boxIndex][digitIndex]) {
                    return false;
                }

                // Record this digit so later cells can detect a duplicate.
                rows[row][digitIndex] = true;
                cols[col][digitIndex] = true;
                boxes[boxIndex][digitIndex] = true;
            }
        }

        // Every filled cell passed all three checks.
        return true;
    }
}