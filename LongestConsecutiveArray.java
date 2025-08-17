import java.util.ArrayList;
import java.util.List;

public class LongestConsecutiveArray {
    public boolean linearSearch(List<Integer> lst, int ele){
        for(int i=0; i< lst.size(); i++){
            if(lst.get(i)==ele){
                return true;
            }
        }
        return false;
    }
    public int solutionOfProblem(List<Integer> lst){
        int longest=1;
        for(int i=0; i<lst.size(); i++){
            int ele = lst.get(i);
            int count=1;
            while(linearSearch(lst,ele+1)==true){
                count += 1;
                ele += 1;
            }
            longest = Math.max(longest, count);
        }
        return longest;
    }
    public static void main(String[] args) {
        List<Integer> lst = new ArrayList<>(List.of(3, 8, 5, 7, 6));
        LongestConsecutiveArray myObj = new LongestConsecutiveArray();
        System.out.println(myObj.solutionOfProblem(lst));

    }
}
