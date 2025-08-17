import java.util.ArrayList;
import java.util.List;

public class LargestSubArrayZero {
    public int maxii = Integer.MIN_VALUE;

    public void solution(ArrayList<Integer> arr, int start, int end, List<Integer> temp,int sum) {
        if (start > end) return;

        temp.add(arr.get(start));
        sum += arr.get(start);

        if(sum == 0)    maxii = Math.max(maxii, temp.size());
        

        solution(arr, start+1, end, temp, sum);

        temp.remove(temp.size()-1);
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(List.of(1, 3, -5, 6, -2));
        LargestSubArrayZero myObj = new LargestSubArrayZero();

        
        for (int i = 0; i < arr.size(); i++) {
            myObj.solution(arr, i, arr.size() - 1, new ArrayList<>(),0);
        }

        System.out.println("Max Length: " + myObj.maxii);
    }
}
