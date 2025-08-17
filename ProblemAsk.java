import java.util.ArrayList;
import java.util.List;

public class ProblemAsk {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(1 , 2,3 ,4,5,6, 2,1));
        int maxii = Integer.MIN_VALUE;
        for(int left=0; left < arr.size()-1; left++){
            for(int right=left+1; right < arr.size(); right++){
                if(arr.get(left)==arr.get(right)){
                    maxii = Math.max(maxii, right-left+1);
                }
            }
        }

        System.out.println("maxii"+maxii);
       

    }
}
