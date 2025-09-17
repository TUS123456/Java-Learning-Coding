import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RainWaterTrapApproachTwo {
    private static List<Integer> prefixMax = new ArrayList<>();
    private static List<Integer> suffixMax = new ArrayList<>();

    public static void calculatePrefixMax(List<Integer> height) {
        int currentMax = 0;
        for (int val : height) {
            currentMax = Math.max(currentMax, val);
            prefixMax.add(currentMax);
        }
    }

    public static void calculateSuffixMax(List<Integer> height) {
        int currentMax = 0;

        for (int i = height.size() - 1; i >= 0; i--) {
            currentMax = Math.max(currentMax, height.get(i));
            suffixMax.add(currentMax);
        }

        Collections.reverse(suffixMax);
    }

    public static void main(String[] args) {
        List<Integer> height = new ArrayList<>(List.of(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1));
        int totalWater = 0;

        calculatePrefixMax(height);
        calculateSuffixMax(height);

        System.out.println("Prefix Max: " + prefixMax);
        System.out.println("Suffix Max: " + suffixMax);

        for (int i = 0; i < height.size(); i++) {
            totalWater += Math.min(prefixMax.get(i), suffixMax.get(i)) - height.get(i);
        }

        System.out.println("Total Water: " + totalWater); // ✅ should print 6
    }
}
