import java.util.ArrayList;
import java.util.List;

public class CombinationSum {

    private static final List<List<Integer>> myList = new ArrayList<>();
    private static void findCombinationSum(List<Integer> arr , int index , int currentSum , int target ,List<Integer> lst){
        if(currentSum==target || !myList.contains(lst)){
            myList.add(new ArrayList<>(lst));
            return;
        }

        if(index == arr.size() || currentSum > target){
            return;
        }


    //Include
    int currentEle = arr.get(index);
    lst.add(currentEle);
    findCombinationSum(arr , index , currentSum+currentEle, target , lst);
    //Exclude
    lst.remove(lst.size()-1);
    findCombinationSum(arr , index+1 , currentSum,target ,lst);
    }
    public static void main(String[] args) {
        int target = 8;
          List<Integer> arr = new ArrayList<>(List.of(10,1,2,7,6,1,5));
        findCombinationSum(arr , 0 , 0 , target, new ArrayList<>());
        System.out.println(myList);
    }
}
