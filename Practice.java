import java.util.Stack;

public class Practice {

    public static void main(String args[] ) {

        String word = "hello";
        Stack<Character> stack  = new Stack();

        for (int i =0; i < word.length(); i++) {
            stack.push(word.charAt(i));


        }
        while(!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

    }




    
}
