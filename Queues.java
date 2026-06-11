import java.util.LinkedList;
import java.util.Queue;

public class Queues {

    public static void main(String [] args) {

        Queue<String> queue = new LinkedList<>();

        queue.add("Lebron");
        queue.add("Brunson");
        queue.add("Wemby");

        System.out.println(queue.poll());
        System.out.println(queue.peek());
        System.out.println(queue.size());
        System.out.println(queue.isEmpty());



    }

}
