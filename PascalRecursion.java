import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class PascalRecursion {
    public static void main(String[] args) {
        int rowIndex=3;
        int[][] matrix = new int[rowIndex+1][rowIndex+1];

        for(int [] row : matrix){
            Arrays.fill(row , -1);
        }
        createSolution(rowIndex , matrix);
    }

      public static int calculatePascalValue(int row , int col, int [][] matrix){
        if(col ==0 || col == row){
            return 1;
        }

        if(matrix[row][col] != -1){
            return matrix[row][col];
        }

        matrix[row][col] =  calculatePascalValue(row -1 , col -1,matrix ) + calculatePascalValue(row-1, col,matrix);
        return matrix[row][col];
    }

    public static List<Integer> createSolution(int rowth ,int [][] matrix){
        List<Integer> result = new ArrayList<>();
        for(int col =0; col <=rowth; col++){
            int value =calculatePascalValue(rowth , col , matrix);
            System.out.print(value + " ");
            result.add(value);
        }

        return result;
    }
}