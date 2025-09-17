import java.util.ArrayList;
import java.util.List;

class Stack {
    private List<Integer> stack = new ArrayList<>();
    private int top = -1;
    private int end;

    Stack(int end) {
        this.end = end;
    }

    void push(int ele) {
        if (this.top < this.end - 1) {
            top++;
            stack.add(top, ele);
        } else {
            System.out.println("Stack Overflow...");
        }
    }
    int top(){
        if(top > 0){
            int result = this.stack.get(top);
            top--;
            return result;
        }else{
          System.out.println("Stack is Under flow...");  
        }
        return -1;
    }

    int pop() {
        if (this.top < 0) { 
            System.out.println("Stack Underflow...");
            return -1; 
        } else {
            int ele = stack.get(top); 
            stack.remove(top);
            this.top--;
            return ele;
        }
    }

    void printStack() {
        for (int i : stack) {
            System.out.println(i);
        }
    }
}

public class StackImplement {
    public static void main(String[] args) {
        Stack myStack = new Stack(5);
        myStack.push(45);
        myStack.push(5);
        myStack.push(58);
        myStack.push(34);

        System.out.println("top "+myStack.top());
        // System.out.println(myStack.pop());
        // System.out.println(myStack.pop()); 
        // System.out.println(myStack.pop()); 
        // System.out.println(myStack.pop()); 
    }
}
