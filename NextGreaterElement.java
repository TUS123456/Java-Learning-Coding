import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NextGreaterElement {

    public static int forCurrentElementFindNextGreaterElement(List<Integer> arr , int index){
        for(int i=index+1; i<arr.size();i++){
            if(arr.get(i) > arr.get(index)){
                return arr.get(i);
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        
        List<Integer> arr = new ArrayList<>(List.of(3,10,4,2,1,2,6,1,7,2,9));
        List<Integer> newarr = new ArrayList<>();
        for(int i=0 ; i<arr.size(); i++){
           int result = forCurrentElementFindNextGreaterElement(arr , i);
           newarr.add(i, result);
        }

        System.out.println(newarr);
    }
}
