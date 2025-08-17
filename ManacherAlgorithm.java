public class ManacherAlgorithm {
    public static void main(String[] args) {
        String str = "cbbd";
        StringBuilder t = new StringBuilder();
        t.append("^");

        for(char val : str.toCharArray()){
             t.append('#').append(val);
        }
         t.append("#$");   
        System.out.println("strr "+ t);
         
        char [] arr = t.toString().toCharArray();
        System.out.println(arr);
        int [] radius = new int[arr.length];

        int center=0;
        int right=0;

        for(int i=1; i<=arr.length-1; i++){
            int mirror = 2* center-1;
            
        }
    }   

}