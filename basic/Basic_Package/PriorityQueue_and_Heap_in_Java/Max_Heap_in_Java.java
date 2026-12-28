package basic.Basic_Package.PriorityQueue_and_Heap_in_Java;
import java.util.Collections;
import java.util.PriorityQueue;


public class Max_Heap_in_Java{
 public static void main(String[] args) {

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
    }
}
