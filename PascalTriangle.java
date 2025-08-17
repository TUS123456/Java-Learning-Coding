import java.util.ArrayList;
import java.util.List;

public class PascalTriangle {
   public static void main(String[] args) {
    int numRows=5;
    List<List<Integer>> result = new ArrayList<>();

    for(int i=0; i <=numRows; i++){
        List<Integer> arr = new ArrayList<>();
        for(int j=0; j<=i; j++){
            if(j==0 || j==i){
                arr.add(1);
            }else{
                int val = result.get(i-1).get(j-1) + result.get(i-1).get(j);
                arr.add(val);
            }
        }
         result.add(arr);

    }
    for(int i =0 ; i<numRows; i++){
        for(int j=0; j<result.get(i).size(); j++){
            System.out.println(result.get(i).get(j));
        }
        System.out.println();   }

   }
}
