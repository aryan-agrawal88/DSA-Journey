package basic.Basic_Package.HashSet_in_Java;

import java.util.HashSet;
import java.util.Scanner;

public class Coding_assignment_6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println(set.size() != n);

        sc.close();
    }
}