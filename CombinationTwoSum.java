import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CombinationTwoSum {
    private static final List<List<Integer>> myList = new ArrayList<>();

    private static void findCombinationSum(List<Integer> arr, int index, int currentSum, int target, List<Integer> lst) {
        if (index == arr.size() || currentSum > target) {
            return;
        }

        if (currentSum == target) {
            myList.add(new ArrayList<>(lst));
            return;
        }
        for (int i = index; i < arr.size(); i++) {
            System.out.println("Current Value" + arr.get(i) + " Current Index " + index +  "Current I value"+i);
            if(i> index && arr.get(i).equals(arr.get(i-1))) continue;
            lst.add(arr.get(i));
            findCombinationSum(arr, i + 1, currentSum+arr.get(i), target, lst);
            lst.remove(lst.size()-1);
        }
    }

    public static void main(String[] args) {
        int target = 8;
        List<Integer> arr = new ArrayList<>(List.of(10, 1, 2, 7, 6, 1, 5));
        Collections.sort(arr); 
        findCombinationSum(arr, 0, 0, target, new ArrayList<>());
        System.out.println(myList);
    }
}
