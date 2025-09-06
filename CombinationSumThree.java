import java.util.ArrayList;
import java.util.List;

public class CombinationSumThree {
    private static List<List<Integer>> totalList = new ArrayList<>();
    private static List<Integer> currentArray = new ArrayList<>();

    public static void findCombinationSum(int num, int target, int currentSum,int start) {
        System.out.println("Current Sum: " + currentSum);
        System.out.println("Current Array: " + currentArray);

        if (currentSum > target) {
            return;
        }
        if (currentArray.size()-1 > num) {
            return;
        }

        if (currentSum == target && currentArray.size() == num) {
            totalList.add(new ArrayList<>(currentArray));
            System.out.println("Reached target: " + currentArray);
            return;
        }

        for (int i = start; i <= 9; i++) {
            currentSum = currentSum + i;
            currentArray.add(i);

            System.out.println("Trying number: " + i + " -> total Sum: " + currentSum);


            findCombinationSum(num, target, currentSum , i+1);

            currentArray.remove(currentArray.size() - 1);
            currentSum = currentSum - i;
        }
    }
    public static void main(String[] args) {
        int num = 3;
        int target = 9;
        findCombinationSum(num, target, 0, 1);
        System.out.println("my Result"+ totalList);
    }
}
