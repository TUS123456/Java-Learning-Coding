import java.util.ArrayList;
import java.util.List;

public class PrefixSum {
    public static void main(String[] args) {
        List<Integer> lst = new ArrayList<>(List.of(1,2,3,4,5));
        List<Integer> prefixListSum = new ArrayList<>(List.of());
        int currentSum = 0;

        for(int val : lst){
            currentSum += val;
            prefixListSum.add(currentSum);
        }

        for(int val:prefixListSum){
            System.out.println(val);
        }
    }   
}
