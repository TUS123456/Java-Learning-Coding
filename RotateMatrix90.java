import java.util.ArrayList;
import java.util.Arrays;

public class RotateMatrix90 {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> myArr = new ArrayList<>();
            myArr.add(new ArrayList<>(Arrays.asList(1, 2, 3)));
            myArr.add(new ArrayList<>(Arrays.asList(4, 5, 6)));
            myArr.add(new ArrayList<>(Arrays.asList(7, 8, 9)));

            int row = myArr.size();
            int col = myArr.get(0).size();
            
            ArrayList<ArrayList<Integer>> myNewArr = new ArrayList<>();


            for(int i=0; i< row; i++){
                myNewArr.add(new ArrayList<>());
            }

            for(int rindex = 0; rindex < row ; rindex++){
                for(int cindex =0; cindex < col; cindex++){
                    myNewArr.get(cindex).add(0, myArr.get(rindex).get(cindex));
                }
            }

            for(ArrayList<Integer> val : myNewArr){
                System.out.print("val"+val);
            }





            
            
        
    }
}
