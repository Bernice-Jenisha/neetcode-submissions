class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row=new boolean[9][9];
        boolean[][] column=new boolean[9][9];
        boolean[][] boxes=new boolean[9][9];
        for(int r=0;r<9;r++)
        {
            for(int c=0;c<9;c++)
            {
                if(board[r][c]=='.')continue;
                int num=board[r][c]-'1';
                int boxindex=(r/3)*3+(c/3);
                if(row[r][num]||column[c][num]||boxes[boxindex][num])return false;
                row[r][num]=true;
                column[c][num]=true;
                boxes[boxindex][num]=true;
            }
        }
        return true;
    }
}
