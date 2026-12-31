class Solution {
    public boolean exist(char [][]board, String word) {
        int m=board.length;
        int n=board[0].length; 
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==word.charAt(0)){
                    if(helper(board,word,i,j,0)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    boolean helper(char [][]board, String word, int row,int col,int idx){
         
        if(idx==word.length()){
            return true;
        }
        
        int m=board.length;
        int n=board[0].length;
         if(row>=m || row<0 || col>=n || col<0 || board[row][col]=='.'){
            return false;
        }
        int rowArr[]={-1,0,1,0};
        int colArr[]={0,1,0,-1};
       
        if(board[row][col]!=word.charAt(idx)){
            return false;
        }
       
        char temp=board[row][col];
        board[row][col]='.';
        for(int i=0;i<4;i++){
            int nRow=row+rowArr[i];
            int nCol=col+colArr[i];
            

                if(helper(board,word,nRow,nCol,idx+1)){
                    return true;
                }
            
        }
        board[row][col]=temp;
        return false;
        
    }
}