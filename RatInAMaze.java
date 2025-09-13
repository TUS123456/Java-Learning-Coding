import java.util.ArrayList;
import java.util.List;

public class RatInAMaze {
    public static List<String> result=new ArrayList<>();

    public static void printSolution(int [][]mat) {
        System.out.println("Solution:");
        for (int row = 0; row < mat.length; row++) {
            for (int cl = 0; cl < mat[0].length; cl++) {
                System.out.print(mat[row][cl] + " ");
            }
            System.out.println();
        }
        System.out.println("----------------");
    }

    public static void findSolutionPath(int row , int col , int[][] mat , String path){

        if (row < 0 || row >= mat.length || col < 0 || col >= mat[0].length) {
            return;
        }

        // if (mat[row][col] == 0 || mat[row][col]==9) {
        //     return;
        // }

        if(mat[row][col] != 1){
            return;
        }


        if(row==mat.length-1 && col == mat[0].length-1){
            mat[row][col]=9;
            result.add(path);
            printSolution(mat);
            mat[row][col]=1;
            return;
        }

    

    

        mat[row][col]=9;

        findSolutionPath(row+1 , col, mat , path +"D"); // Downward
        findSolutionPath(row-1, col , mat , path + "U"); //upward
        findSolutionPath(row, col-1, mat , path + "L");  // left
        findSolutionPath(row, col+1, mat , path + "R"); // right

        mat[row][col]=1;
        return;
        
    }
    public static void main(String[] args) {
        int [][] mat = {
            {1,0,0,0},
            {1,1,0,1},
            {1,1,0,0},
            {0,1,1,1}
        };

        findSolutionPath(0,0, mat,"");
        System.out.println(result);
    }
}
