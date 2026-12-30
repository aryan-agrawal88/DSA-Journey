package basic.Basic_Package.HashSet_in_Java;
import java.util.HashSet;
import java.util.Scanner;


public class Traversing_a_HashSet {
    public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);

        HashSet<Integer> set = new HashSet<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println(set);
        System.out.println("Unique elements: " + set.size());

        sc.close();
    }
}
