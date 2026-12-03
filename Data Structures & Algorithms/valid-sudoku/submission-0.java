class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Character, Integer> map = new HashMap<>();
        for (char[] row : board) {
            map.clear();
            for (char n : row) {
                if (n != '.') {
                    if (map.containsKey(n))
                        return false;
                    else
                        map.put(n, 1);
                }
            }
        }
        map.clear();
        for (int i = 0; i < 9; i++) {
            map.clear();
            for (int j = 0; j < 9; j++) {
                if (board[j][i] != '.') {
                    if (map.containsKey(board[j][i]))
                        return false;
                    else
                        map.put(board[j][i], 1);
                }
            }
        }
        for (int boxRow = 0; boxRow < 9; boxRow += 3) {
            for (int boxCol = 0; boxCol < 9; boxCol += 3) {
                map.clear();

                for (int row = boxRow; row < boxRow + 3; row++) {
                    for (int col = boxCol; col < boxCol + 3; col++) {
                        char digit = board[row][col];

                        if (digit == '.') {
                            continue;
                        }

                        if (map.containsKey(digit)) {
                            return false;
                        }

                        map.put(digit, 1);
                    }
                }
            }
        }

        return true;
    }
}
