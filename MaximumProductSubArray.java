import java.util.ArrayList;
import java.util.List;

class MaximumProductSubArray{
    public static void generateAllSubArray(ArrayList<Integer> arr,  int start , int end ,  List<List<Integer>> lst){
        if(end == arr.size()){
            return;
        }
        List<Integer> temp=new ArrayList<>();
        if(start > end){
            generateAllSubArray(arr , 0 , end+1 , lst);
        }else{
            for(int i=start; i<=end; i++){
                temp.add(arr.get(i));
            }
            lst.add(temp);
             generateAllSubArray(arr , start+1 , end,lst);   
        }        
    }
    public static Integer calculateMaxProduct(List<Integer> arr){
        int result=1;
        for(int val : arr){
            result *= val;
        }
        return result;
    }
    public static void main(String[] args) {
        int maxii = Integer.MIN_VALUE;
        List<List<Integer>> lst = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>(List.of(1,2,-3,0,-4,-5));
        generateAllSubArray(arr , 0 , 0 , lst);
        for(List<Integer> newArray : lst){
           maxii =  Integer.max(calculateMaxProduct(newArray),maxii);
        }

        System.out.println(maxii);
    }
}