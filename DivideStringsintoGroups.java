import java.util.ArrayList;
import java.util.List;

public class DivideStringsintoGroups {
    public static void main(String[] args) {
        String str = "abcdefghij";
        List<String> result = new ArrayList<>();
        StringBuilder temp =new StringBuilder();
        for(char val : str.toCharArray()){
            temp.append(val);
            if(temp.length()==3){
                result.add(temp.toString());
                temp=new StringBuilder();
            }
        }
       
        while(temp.length() != 3){
            System.out.println(temp.length());
            temp.append("x");
        }
        result.add(temp.toString());
        System.out.println(result);
    }
}
