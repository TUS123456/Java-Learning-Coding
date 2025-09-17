import java.util.ArrayList;
import java.util.List;

public class NextGreaterElementToTheRight {

    public static int findSizeNextGreaterElement(int index , List<Integer> arr){
        int count=0;

        for(int idx=index+1; idx<arr.size(); idx++){
            if(arr.get(index) < arr.get(idx)){
                count++;
            }
        }
        
        
        return count;
    }
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(1, 2, 3, 4, 1));
        List<Integer> indices = new ArrayList<>(List.of(0, 5));
        List<Integer> result=new ArrayList<>();


        for(int idx=0; idx < indices.size(); idx++){
            int index=indices.get(idx);
            int size = findSizeNextGreaterElement(index , arr);
            result.add(size);
        }

        System.out.println("My Result" + result );


    }    
}
