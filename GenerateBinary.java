import java.util.ArrayList;

public class GenerateBinary {
    public static String generateString(int num){
        String str=" ";
        while(num !=0){
            int b = num % 2;
            System.out.println("b "+b);
            str =str + b;
             System.out.println("sum "+ str);
            num = num/2;
        }
        
        return str;
    } 
    public static void main(String[] args) {
        int num=3;
        java.util.List<String> lst = new ArrayList<>();

        for(int i=0; i<=num; i++){
            String result = generateString(i);
            result= result.trim();
            if(result.length() <= num){
                int remain = num-result.length();
                for(int j=0; j<remain;j++){
                    result = "0"+result;
                }
            }
            
            lst.add(result);
        }
    

        System.out.println(lst);
    }
}
