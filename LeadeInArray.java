import java.util.ArrayList;
import java.util.List;

public class LeadeInArray {
    public static void main(String[] args) {
        int [] arr = {4, 7, 1, 0};
        List<Integer> ans= new ArrayList<>();
        Integer curr=0;
        for(int i=0; i < arr.length; i++){
            curr = arr[i];
            boolean isLeader=true;
            for(int j = i+1 ; j< arr.length; j++){
                if(curr < arr[j]){
                    isLeader=false;
                    break;
                }
            }
            if(isLeader){
                ans.add(curr);
            }
        }

        System.out.println("val + " + ans);
    }
}
