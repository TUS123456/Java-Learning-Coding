public class StringLearning {
    public static void main(String[] args) {
        String val = "Tushar";

        String result = val.substring(0,val.length());
        System.out.println("result "+ result);

        //System.out.println(val.substring(3));
        // IntStream stream = val.chars();

        // stream.forEach(System.out::println);
        // val.chars()
        //         .mapToObj(c -> (char) c)
        //         .forEach(System.out::println);
    }
}
