import java.util.HashMap;
import java.util.Map;

public class majorityElement {
    public static void main(String[] args) {
        int arr[]= {1,2,2,3,2};
        Map<Integer , Integer> map = new HashMap<>();

        for(int val: arr){
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue() > arr.length /3 ){
                 System.out.println("Key"+entry.getKey());
            }
          
        }

     }
}
