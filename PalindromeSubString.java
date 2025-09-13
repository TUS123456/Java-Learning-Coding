import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;

public class PalindromeSubString {

    public static List<List<String>> result =  new ArrayList<>();


    public static boolean isPlaindromeString(String currentString){
          System.out.println("getAllSubString");
        int start =0;
        int end= currentString.length()-1;

        while(start <= end){
            if(currentString.charAt(start) != currentString.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        System.out.println(start+"      "+end);
        return true;
    }
    public static void getAllSubString(String str , int index , List<String> currentString){
        if(index==str.length()){
            result.add(new ArrayList<>(currentString));
            return;
        }



        for(int end = index ; end < str.length(); end++){
            String currentStr = str.substring(index, end+1);
            if(isPlaindromeString(currentStr)){
                currentString.add(currentStr);
                getAllSubString(str , end+1 , currentString );

                System.out.println(end +"    "+ index);
                currentString.remove(currentString.size()-1);
            }
        }
    }
    public static void main(String[] args) {
        String str = new String("aab");
        getAllSubString(str , 0 , new ArrayList<>());
        System.out.println("My Result"+result );
    }
}
