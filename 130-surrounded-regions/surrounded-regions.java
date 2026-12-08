class Solution {
    public void solve(char[][] board) {
        int nr=board.length;
        int nc=board[0].length;
        //for checking row 0 and last
        for(int j=0;j<nc;j++){
            if(board[0][j]=='O') dfs(0,j,board,nr,nc);
            if(board[nr-1][j]=='O') dfs(nr-1,j,board,nr,nc);
        }
        //for checking column 0 and last 
        for(int i=0;i<nr;i++){
            if(board[i][0]=='O') dfs(i,0,board,nr,nc);
            if(board[i][nc-1]=='O') dfs(i,nc-1,board,nr,nc);
        }
        for(int i=0;i<nr;i++){
            for(int j=0;j<nc;j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }
                if(board[i][j]=='V'){
                    board[i][j]='O';
                }
            }
        }
    }

    public void dfs(int i,int j,char[][]board,int nr,int nc){
        if(i<0||i>nr-1 || j<0 || j>nc-1 || board[i][j] !='O'){
            return;
        }
        board[i][j]='V';

        
        dfs(i,j+1,board,nr,nc);
        dfs(i+1,j,board,nr,nc);
        dfs(i,j-1,board,nr,nc);
        dfs(i-1,j,board,nr,nc);
    }
}