import java.util.ArrayList;
import java.util.List;

public class RainWateTrap {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(4, 2, 0, 3, 2, 5));
        int res=0;

        for(int currentIndex=1; currentIndex<arr.size(); currentIndex++){
            int left = arr.get(currentIndex);
            for(int leftIndex =0; leftIndex < currentIndex; leftIndex++){
                left=Math.max(left,arr.get(leftIndex));
            }
            int right=arr.get(currentIndex);
            for (int rightIndex = currentIndex+1;  rightIndex< arr.size(); rightIndex++) {
                right = Math.max(right, arr.get(rightIndex));
            }

            res += Math.min(left, right) - arr.get(currentIndex);   
            System.out.println("Current Result"+ res);
        }

        System.out.println("Result"+ res);


    }
}
