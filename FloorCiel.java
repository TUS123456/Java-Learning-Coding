import java.util.ArrayList;
import java.util.List;

public class FloorCiel {

    public int[] mySolution(ArrayList<Integer> arr , int size , int target){
        int floor =-1;
        int ciel = -1;
        int start = 0;
        int end= size -1;


        while(start <= end){
            int mid = start +(end-start) / 2;
            if(arr.get(mid)==target){
               return new int[]{mid , mid};
            }
            else if(arr.get(mid)  < target){
                floor = mid;
                start = mid+1;
            }else{
                ciel = mid;
                end = mid-1;
            }
        }
       
        return new int[]{floor , ciel};
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(3, 4, 4, 7, 8, 10));
        int size = 6;
        int target = 5;
        FloorCiel myObj = new FloorCiel();
        int [] result =  myObj.mySolution(arr , size , target);
        System.out.println(arr.get(result[0])+ " " +arr.get(result[1]));
    }
}
