import java.util.Queue;
import java.util.LinkedList;

public class MorePractice {

    public static void main(String [] args) {

        Queue<String> customers = new LinkedList<>();

        customers.add("John");
        customers.add("Rob");
        customers.add("Sarah");
        customers.add("jim");
        customers.add("Emma");

            while(!customers.isEmpty()) {
                System.out.println("Now serving: " + customers.poll());

            }
        



    }



}