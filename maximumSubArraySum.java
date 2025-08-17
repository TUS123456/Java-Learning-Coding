import java.util.ArrayList;
import java.util.List;

public class maximumSubArraySum {


    public int calculateSubArraySum( ArrayList<Integer> myArray , int start , int end){
        if(start == end){
            return myArray.get(start);
        }
        int left_Array_Sum = Integer.MIN_VALUE;
        int right_Array_Sum = Integer.MIN_VALUE;
        int mid = start + (end - start ) / 2;
       
        int left_element = calculateSubArraySum(myArray , start , mid);
        int rigth_element = calculateSubArraySum(myArray , mid+1 , end);

        int left_Sum =0 , right_Sum=0;

        for(int i=mid; i >=start; i--){
            left_Sum += myArray.get(i);
            left_Array_Sum=Math.max(left_Array_Sum , left_Sum);
        }
          for(int i=mid+1; i <= end; i++){
            right_Sum += myArray.get(i);
            right_Array_Sum=Math.max(right_Array_Sum , right_Sum);
        }
        return Math.max(left_Array_Sum + right_Array_Sum , Math.max(left_element, rigth_element));
    }
    public int maximumSubArraySumCalculate( ArrayList<Integer> myArray){
        int start=0;
        int end = myArray.size()-1;       
        return calculateSubArraySum(myArray , start , end);
    }
    public static void main(String[] args) {
        ArrayList<Integer> myArray = new ArrayList<>(List.of(-2,1,-3,4,-1,2,1,-5,4));   
        maximumSubArraySum myObj = new maximumSubArraySum();
        System.out.println( myObj.maximumSubArraySumCalculate(myArray));
    }
}
