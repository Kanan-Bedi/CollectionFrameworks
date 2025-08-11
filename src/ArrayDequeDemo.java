import java.util.ArrayDeque;

//Double ended queue
//Fast han linked list for queue operations

public class ArrayDequeDemo {
    public static void main(String[] args){
        java.util.ArrayDeque<String> dq = new ArrayDeque<>();
        dq.add("First");
        dq.addLast("Second");
        dq.addFirst("Zero");

        System.out.println(dq);

    }
}
