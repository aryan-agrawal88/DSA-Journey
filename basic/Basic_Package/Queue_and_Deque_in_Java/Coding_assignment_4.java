package basic.Basic_Package.Queue_and_Deque_in_Java;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;
public class Coding_assignment_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<n;i++){
            queue.offer(sc.nextInt());
        }
        int add = 0;
        for(int i=0;i<n;i++){
            add += queue.poll();
        }
sc.close();
        System.out.println(add);
    }
    
}

//Time Complexity: O(n) 
//Space Complexity: O(n)