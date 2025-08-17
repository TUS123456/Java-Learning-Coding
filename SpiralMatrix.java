import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> matrix =new ArrayList<>();
        matrix.add(new ArrayList<>(List.of(1, 2, 3, 4 )));
        matrix.add(new ArrayList<>(List.of(5, 6, 7, 8 )));
        matrix.add(new ArrayList<>(List.of( 9, 10, 11, 12 )));
        matrix.add(new ArrayList<>(List.of(13, 14, 15, 16)));

        List<Integer> spiralResult=new ArrayList<>();

        int top=0,left=0, bottom = matrix.size()-1, right=matrix.get(0).size()-1;

        while(top <= bottom && left <=right){
           for(int i=left; i<=right;i++){
                spiralResult.add(matrix.get(top).get(i));
           }
           top++;
           for(int j=top; j <=bottom;j++){
            spiralResult.add(matrix.get(j).get(right));
           }
           right--;

          if(top <= bottom){
             for(int k=right; k>=left;k--){
             spiralResult.add(matrix.get(bottom).get(k));
           }
           bottom--;
          }

          if(left <= right){
            for(int m=bottom; m>=top;m--){
               spiralResult.add(matrix.get(m).get(left));
            }
            left++;
          }
        }
        System.out.println("spiralresult"+spiralResult);
    }
}
