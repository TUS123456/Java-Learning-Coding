import java.util.ArrayList;
import java.util.List;

public class NextGreaterElementTwo {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(1,2,1));
        List<Integer> storeNextElement = new ArrayList<>();
        java.util.Stack<Integer> stk = new java.util.Stack<>();
        System.out.println(arr);
        for(int index =0 ; index < arr.size(); index++){
           stk.push(arr.get(index));
        }
    }
}
