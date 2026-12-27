package basic.Basic_Package.Queue_and_Deque_in_Java; 
import java.util.Queue;
import java.util.LinkedList;
public class Queue_and_Deque_in_Java {
    public static void main(String[] args) {
        
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        System.out.println( queue);
        System.out.println(queue.poll());
        System.out.println(queue);
        System.out.println(queue.peek());
    
    }}