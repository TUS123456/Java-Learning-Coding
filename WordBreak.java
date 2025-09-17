import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class WordBreak {
    public static Boolean wordBreak(String str , int index ,Set<String> wordDict , Map<Integer, Boolean> DP){
        if(index==str.length()){
            return true;
        }

        if(DP.containsKey(index)){
            return DP.get(index);
        }


        for(int end=index+1; end <=str.length(); end++){
            String prefix = str.substring(index, end);
            System.out.println("prefix  "+ prefix);
            if(wordDict.contains(prefix) && wordBreak(str , end, wordDict, DP)){
                DP.put(index, true);
                return true;
            }
        }

        DP.put(index, false);
        return false;

    }
    public static void main(String[] args) {
        String str = new String("leetcode");
        Map<Integer , Boolean> DP=new HashMap<>();
        Set<String> wordDict = new HashSet<>(Arrays.asList("leet", "code"));
        System.out.println(wordBreak(str , 0 , wordDict , DP));
    }
}
