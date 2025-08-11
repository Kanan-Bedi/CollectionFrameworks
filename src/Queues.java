import java.util.PriorityQueue;

public class Queues {
    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(6);
        pq.add(9);
        pq.add(5);
        pq.add(7);
        while (!pq.isEmpty()){
            System.out.println(pq.poll());
        }

    }

}
