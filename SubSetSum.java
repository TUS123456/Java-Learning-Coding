import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SubSetSum {
    private static final List<List<Integer>> myList = new ArrayList<>();
    private static final List<Integer> mySumList = new ArrayList<>();



    private static void getAllSubSetSum(List<Integer> arr , int index , List<Integer> currentList){
        if(index == arr.size()){
            if(!myList.contains(currentList)){
                myList.add(new ArrayList<>(currentList));
            }
            return;
        }

        //Include
        currentList.add(arr.get(index));
        getAllSubSetSum(arr, index+1, currentList);

        // Remove Element from End
        currentList.remove(currentList.size()-1);
        //Exclude
        getAllSubSetSum(arr, index+1, currentList);
    }

    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(1,2,2));
        
        getAllSubSetSum(arr , 0 , new ArrayList<>());
        Collections.sort(mySumList);

        System.out.println(mySumList+ " " +myList);
    }
}
