import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Permutation {

    public void SolvePermutation( ArrayList<Integer> arr , int index , ArrayList<ArrayList<Integer>> store){
        if(index == arr.size()){
            store.add(new ArrayList<>(arr));
            return;
        }
        
        for(int i = index ; i < arr.size(); i++){
            Collections.swap(arr, index, i);
            SolvePermutation(arr , index +1 , store);
            Collections.swap(arr, index, i);
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr =  new ArrayList<>(List.of(2,3,4,5,7));
        ArrayList<ArrayList<Integer>> Store = new ArrayList<>();
        
        Permutation myObj = new Permutation();
        myObj.SolvePermutation(arr , 0 , Store);

        System.out.println("val "+ Store.size());

        for(ArrayList<Integer> val : Store){
            System.out.println("val "+ val);
        }
        
    }
}
