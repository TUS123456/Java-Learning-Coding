import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Sum4 {
    public static void main(String[] args) {
        int [] arr = {1,0,-1,0,-2,2};
        Arrays.sort(arr);

        List<List<Integer>> result = new ArrayList<>();

        for(int index = 0; index < arr.length -3; index++){
            for(int nextINdex=index+1; nextINdex<arr.length -2; nextINdex++){
                int left=nextINdex+1;
                int right= arr.length-1;

                while (left < right) {
                    int total = arr[index] +arr[nextINdex] +  arr[left]+ arr[right];
                    if(total == 0){
                        List<Integer> val = Arrays.asList(arr[index] , arr[nextINdex] , arr[left] , arr[right]);
                        if(!result.contains(val)){
                            result.add(val);
                        }
                        
                        while ( left < right && arr[left] == arr[left+1]) left++; 
                        while ( left < right && arr[right] == arr[right-1]) right++; 
                        left++;
                        right--;
                    }else if(total < 0){
                        left++;
                    }else{
                        right--;
                    }
                }
            }
        }

        for(List<Integer> val:result){
            System.out.println(val);
        }
        


    }   
}
