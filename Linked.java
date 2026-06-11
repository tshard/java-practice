import java.util.LinkedList;

public class Linked {

    public static void main(String args[]) {
        LinkedList<String> list = new LinkedList<>();

        list.add("Warriors");
        list.addFirst("Lakers");
        list.addLast("Mavericks");
        list.addLast("Spurs");
        list.addFirst("knicks");

        for(int i =0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        list.remove(2);

        for(int i =0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }



    }

    // expected output: knicks Lakers warriors, mavericks, spurs
    

    
}
