import java.util.*;

public class ValidParent {
    public static void main(String[] args) {
        String s = "(]";
        java.util.Stack<Character> stk = new java.util.Stack<>();


        for (char ch : s.toCharArray()) {
            System.out.println("ch....." + ch);

    
            if (ch == '(' || ch == '{' || ch == '[') {
                stk.push(ch);
            } else {
                if (stk.isEmpty()) {
                    System.out.println("Invalid Parenthesis!....");
                    return;
                }

               
                char tp = stk.pop();
                System.out.println("Stk Top: " + tp);

                
                if ((ch == ')' && tp != '(') ||
                        (ch == '}' && tp != '{') ||
                        (ch == ']' && tp != '[')) {
                    System.out.println("Invalid Parenthesis!....");
                    return;
                }
            }

            System.out.println("Stack: " + stk);
        }

        if (stk.isEmpty()) {
            System.out.print("Valid Parenthesis");
        } else {
            System.out.print("Invalid Parenthesis....");
        }
    }
}
