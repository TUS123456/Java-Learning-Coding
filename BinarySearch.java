import java.util.ArrayList;
import java.util.List;

public class BinarySearch {

    public int mySolution( ArrayList<Integer> arr , int taregt , int start ,int end){
        if(start > end){
            return -1;
        }

        int mid = start + (end- start) / 2;
        if(arr.get(mid)== taregt){
            return mid;
        }else if(arr.get(mid) > taregt){
            return mySolution(arr , taregt , start ,mid-1);
        }else{
            return mySolution(arr , taregt , mid+1,end);
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(-1,0,3,5,9,12));
        int target = 16;

        BinarySearch myObj = new BinarySearch();
        int end = arr.size();
        System.out.println(myObj.mySolution(arr , target , 0 , end));
    }
}
