import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class suffixSum {
    public static void main(String[] args) {
        List<Integer> lst = new ArrayList<>(List.of(15, 10, 25, 5, 10, 20));
        List<Integer> suffixSum = new ArrayList<>();
        int currentSum = 0;

        for (int i = lst.size() - 1; i >= 0; i--) {
            currentSum += lst.get(i);
            suffixSum.add(currentSum);
        }

        Collections.reverse(suffixSum);

        System.out.println("Suffix Sum: " + suffixSum);
    }
}
