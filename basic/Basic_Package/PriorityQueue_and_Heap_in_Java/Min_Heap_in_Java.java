package basic.Basic_Package.PriorityQueue_and_Heap_in_Java;
import java.util.PriorityQueue;
public class Min_Heap_in_Java {
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(5);
        minHeap.offer(2);
        minHeap.offer(8);

        while (!minHeap.isEmpty()) {
            System.out.println(minHeap.poll());
        
            
        } 
    }
}
