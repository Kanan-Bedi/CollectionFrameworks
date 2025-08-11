import java.util.LinkedList;

//Doubly Linked List, Fast insertion/removal anywhere, slower random access
//use case: implementing queues, undo/redo operatinos

public class LinkedListDemo {
    public static void main(String[] args){
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Write Report");
        tasks.add("Email Client");
        tasks.addFirst("Atend meeting");
        System.out.println(tasks);
    }
}
