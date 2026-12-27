package basic.Basic_Package.Queue_and_Deque_in_Java;

import java.util.Deque;
import java.util.ArrayDeque;

public class ArrayDequeExample {
    public static void main(String[] args) {

        Deque<Integer> deque = new ArrayDeque<>();

        deque.offer(1);
        deque.offer(2);
        deque.offer(3);

        System.out.println(deque);
        System.out.println(deque.poll());
        System.out.println(deque);
        System.out.println(deque.peek());
    }
}