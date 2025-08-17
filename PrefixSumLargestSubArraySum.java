import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PrefixSumLargestSubArraySum {
   
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(9, -3, 3, -1, 6, -5));

        Map<Integer , Integer> prefixMap = new HashMap<>();
        int sum =0;
        int maxii=0;

        for(int i=0; i<arr.size(); i++){
            sum += arr.get(i);

            if(sum ==0){
                maxii +=1;
            }

            if(prefixMap.containsKey(sum)){
                int prevIndex = prefixMap.get(sum);
                maxii=Math.max(maxii,i-prevIndex);
            }else{
                prefixMap.put(sum , i);
            }
        }
        System.out.println("maxLenght "+ maxii);
    }
}
