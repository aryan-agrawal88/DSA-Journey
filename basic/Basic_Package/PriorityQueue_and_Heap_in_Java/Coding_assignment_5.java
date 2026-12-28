package basic.Basic_Package.PriorityQueue_and_Heap_in_Java;
import java.util.PriorityQueue;
import java.util.Collections;
import java.util.Scanner;
public class Coding_assignment_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; i++) {
            maxHeap.offer(sc.nextInt());
        }
   int k = sc.nextInt();

for (int i = 0; i < k - 1; i++) {
    maxHeap.poll();
}

System.out.println(maxHeap.peek());
        
        sc.close();
    }
}


//Time Complexity: O(n log n) because we are inserting n elements into the max heap, and each insertion takes O(log n) time. The overall time complexity is O(n log n).
//Space Complexity: O(n) because we are storing n elements in the max heap.