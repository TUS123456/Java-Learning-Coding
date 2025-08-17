import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Sum3 {
    public int currentSum(List<Integer> currentTriplet){
        int sum = 0;
        for (int val : currentTriplet){
            sum += val;
        }
        return sum;
    }

    public void mySolution(int[] arr, int index, List<Integer> currentTriplet, List<List<Integer>> result){
        if (currentTriplet.size() == 4){
            if (currentSum(currentTriplet) == 0){
                List<Integer> triplet = new ArrayList<>(currentTriplet);
                Collections.sort(triplet);
                if (!result.contains(triplet)){
                    result.add(triplet);
                }
            }
            return;
        }

        for (int i = index; i < arr.length; i++){
            // Skip duplicates in the recursive tree
            if (i > index && arr[i] == arr[i - 1]){
                continue;
            }
            currentTriplet.add(arr[i]);
            mySolution(arr, i + 1, currentTriplet, result);
            currentTriplet.remove(currentTriplet.size() - 1);
        }
    }

    public static void main(String[] args){
        int[] arr = {-1, 0, 1, 2, -1, -4};
        Arrays.sort(arr);  

        Sum3 solver = new Sum3();
        List<List<Integer>> result = new ArrayList<>();

        solver.mySolution(arr, 0, new ArrayList<>(), result);

        System.out.println("All unique triplets that sum to 0:");
        for (List<Integer> triplet : result){
            System.out.println(triplet);
        }
    }
}
