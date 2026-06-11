import java.util.Stack;

public class Stacks {

    public static void main(String []args){

        Stack<String> stack = new Stack<>();

        stack.push("Lebron");
        stack.push("Curry");
        stack.push("Wemby");
        stack.push("Durant");
        stack.push("Brunson");

        System.out.println(stack.pop());
        System.out.println(stack.peek());
        System.out.println(stack.isEmpty());
        System.out.println(stack.size());



    }




}