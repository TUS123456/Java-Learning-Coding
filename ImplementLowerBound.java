import java.util.ArrayList;
import java.util.List;

public class ImplementLowerBound {
    public int mySolution(ArrayList<Integer> arr , int x,int start ,int  end){
        if(start > end){
            return start;
        }

        int mid= start + (end - start ) / 2;
        if(arr.get(mid) > x){
            System.out.println("mid : "+ mid+ "start : "+start);
            return mySolution(arr, x, start, end=mid-1);
        }else{
             return mySolution(arr, x, start=mid+1, end);
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(3,5,8,9,15,19));
        int x = 9;
        int end = 6;
        ImplementLowerBound myObj= new ImplementLowerBound();

       System.out.println( myObj.mySolution(arr ,  x , 0 , end));

    }
}
