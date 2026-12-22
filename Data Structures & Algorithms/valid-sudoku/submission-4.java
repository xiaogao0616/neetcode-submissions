class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int  i = 0; i < board.length; i++){
            int mask = 0;
            for (int j = 0; j < board[i].length; j++){
                int d = board[i][j] - '0';
                if (board[i][j] != '.'){
                    if ((mask & (1 << d)) != 0){
                        return false;
                    }
                    mask = mask | (1 << d); 
                }
            }
        }
        for (int i = 0; i < board[0].length; i++){
            int mask = 0;
            for (int j = 0; j < board.length; j++){
                int d = board[j][i] - '0';
                if (board[j][i] != '.'){
                    if ((mask & (1 << d)) != 0){
                        return false;
                    }
                mask = mask | (1 << d);
                }
            }
        }
        for (int  i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                int mask = 0;
                for (int k = 0; k < 3; k++){
                    for (int l = 0; l < 3; l++){
                        int d = board[i * 3 + k][j * 3 + l] - '0';
                        if (board[i * 3 + k][j * 3 + l] != '.'){
                            if ((mask & (1 << d)) != 0){
                                return false;
                            }
                        mask = mask | (1 << d);
                        }
                    }
                }
            }
        }
        return true;
    }
}
