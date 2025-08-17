import java.util.ArrayList;
import java.util.List;

public class LeaderInArray {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(4, 7, 1, 0));
        List<Integer> lst = new ArrayList<>();
        for(int i=0; i<arr.size(); i++){
            Boolean isLeader=true;
            int curr = arr.get(i);
            for(int j=i+1; j<arr.size(); j++){
                if(curr < arr.get(j)){
                    isLeader=false;
                }
            }
            if(isLeader){
                lst.add(curr);
            }
        }
        System.out.println(lst);
    }
}