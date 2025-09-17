import java.util.ArrayList;
import java.util.List;

public class NextSmallerElement {

    public static int findNextSmallerElement(int index , List<Integer> arr){
        for(int idx=index+1; idx < arr.size(); idx++){
            if(arr.get(index) > arr.get(idx)){
                return arr.get(idx);
            }
        }

        return -1;
    }
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(13, 7, 6, 1));
        List<Integer> result = new ArrayList<>();

        for(int index = 0 ; index < arr.size(); index++){
            int ele = findNextSmallerElement(index , arr);
                result.add(index, ele);
        }

        System.out.println("My Result...."+ result);
    }
}
