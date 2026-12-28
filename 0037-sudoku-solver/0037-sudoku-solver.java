class Solution {

    boolean helper(char[][] board,int row,int col){
        if(row==9){
            return true;
        }
        int nextRow=row;
        int nextCol=col+1;
        if(col==8){
            nextRow=row+1;
            nextCol=0;
        }
        if(board[row][col]!='.'){
            return helper(board,nextRow,nextCol);
        }

        for(char dig='1';dig<='9';dig++){
            if(isSafe(board,dig,row,col)){
                board[row][col]=dig;
                if(helper(board,nextRow,nextCol)){
                    return true;
                }
                board[row][col]='.';
            }
        }
        return false;
    }
    public void solveSudoku(char[][] board) {
        helper(board,0,0);
    }
    boolean isSafe(char board[][],char dig,int row,int col){
        for(int i=0;i<9;i++){
            if(board[row][i]==dig){
                return false;
            }
        }
        for(int i=0;i<9;i++){
            if(board[i][col]==dig){
                return false;
            }
        }
        int sRow=(row/3)*3;
        int sCol=(col/3)*3;
        for(int i=sRow;i<=sRow+2;i++){
            for(int j=sCol;j<=sCol+2;j++){
                if(board[i][j]==dig){
                    return false;
                }
            }
        }
        return true;
    }

}