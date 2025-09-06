import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LetterCombination {
    private static final Map<String, String> storeData = new HashMap<>();
    private static final List<String> result = new ArrayList<>();

    public static void insertDataonMap() {
        storeData.put("2", "abc");
        storeData.put("3", "def");
        storeData.put("4", "ghi");
        storeData.put("5", "jkl");
        storeData.put("6", "mno");
        storeData.put("7", "pqrs");
        storeData.put("8", "tuv");
        storeData.put("9", "wxyz");
    }


    public static void createCombination(String [] storeAlldigitString , StringBuilder  currentString ,int index ){
        if(index == storeAlldigitString.length){
            result.add(new String(currentString));
            System.out.println("currentString"+currentString);
            return;
        }


        String currStr = storeAlldigitString[index];
        for(int i=0; i<currStr.length(); i++){
            currentString.append(currStr.charAt(i));
             System.out.println("currentString"+index+"      "+currentString);
            createCombination(storeAlldigitString , currentString , index+1);
            currentString.deleteCharAt(currentString.length()-1);

        }
    }

    public static void main(String[] args) {
        insertDataonMap();
        String digit = "23";
        String [] storeAlldigitString =  new String[digit.length()];
        for(int i=0 ;i <digit.length(); i++){
            String key = String.valueOf(digit.charAt(i));
            storeAlldigitString[i] = storeData.get(key);
        }
        createCombination(storeAlldigitString , new StringBuilder(), 0);
        System.out.println("my String"+ result);
    }
}
