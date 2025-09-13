public class WordSearch {

    public static boolean findWordExist(int i ,int j ,char[][] board ,String word ,int index){  


        if(index == word.length()) return true;

        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length 
           || board[i][j] != word.charAt(index)) {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#';


        boolean found = findWordExist(i , j+1 , board , word , index+1) || 
                        findWordExist(i, j-1, board, word, index+1) ||    
                        findWordExist(i-1, j, board, word, index+1) ||    
                        findWordExist(i+1, j, board, word, index+1);     

        board[i][j] = temp;

        return found;
    }

    public static void main(String[] args) {
        char [][] board = {
            {'A','B','C','E'},
            {'S','F','C','S'},
            {'A','D','E','E'}
        };
        String word = "ABCCED";
        boolean result=false;

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){
                if(board[i][j] == word.charAt(0)){
                    if(findWordExist(i , j , board , word , 0)){
                        result = true;
                        break;
                    }
                }
            }
        }
        System.out.println("Result Exist or not: " + result);
    }
}
