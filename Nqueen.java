public class Nqueen {
    public static int [][]board = new int[4][4];
    public static boolean is_Safe_to_Placed_Queen(int row , int col){
        
        //check for Particular Row
        for(int c=0; c<col; c++){
            if(board[row][c]==1) return false;
        }


        //Check for upper left Side
        for(int r=row , c=col; r >=0 && c >=0 ; r--,c--){
            if(board[r][c]==1) return false;
        }

        //check for lower left Side
        for(int r=row , c=col; r<board.length && c>=0; r++,c--){
            if(board[r][c]==1) return false;
        }
        
        return true;
    }

    public static void printQueen(){
    System.out.println("Solution:");
    for(int row = 0; row < board.length; row++){
        for(int cl=0; cl < board[0].length; cl++){
            System.out.print(board[row][cl]+" ");
        }
        System.out.println();
    }
    System.out.println("----------------");
}
    public static void getNQueenPlaced(int col , int queen){
            if(col == queen){
                printQueen();
                return;
            }
        
        for(int i=0; i<queen;i++){
            if(is_Safe_to_Placed_Queen(i , col)){
                board[i][col]=1;
                getNQueenPlaced(col+1 , queen);
                 board[i][col]=0;
            }
        }

    }
    public static void main(String[] args) {
        int queen=4;
        getNQueenPlaced(0,queen);
    }
}
