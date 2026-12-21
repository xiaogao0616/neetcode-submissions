class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> set  = new HashSet<>();
        for (int  i = 0; i < board.length; i++){
            for (int j = 0; j < board[i].length; j++){
                if (board[i][j] != '.'){
                    if (set.contains(board[i][j])){
                        return false;
                    }
                set.add(board[i][j]);
                }
            }
            set.clear();
        }
        for (int i = 0; i < board[i].length - 1; i++){
            for (int j = 0; j < board.length; j++){
                if (board[j][i] != '.'){
                    if (set.contains(board[j][i])){
                        return false;
                    }
                set.add(board[j][i]);
                }
            }
            set.clear();
        }
        for (int  i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                for (int k = 0; k < 3; k++){
                    for (int l = 0; l < 3; l++){
                        if (board[i * 3 + k][j * 3 + l] != '.'){
                            if (set.contains(board[i * 3 + k][j * 3 + l])){
                                return false;
                            }
                        set.add(board[i * 3 + k][j * 3 + l]);
                        }
                    }
                }
                set.clear();
            }
        }
        return true;
    }
}
