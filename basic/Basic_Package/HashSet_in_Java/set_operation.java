package basic.Basic_Package.HashSet_in_Java;
import java.util.HashSet;
public class set_operation {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        HashSet<Integer> b = new HashSet<>();

        a.add(1);
        a.add(2);
        a.add(3);

        b.add(3);
        b.add(4);
        b.add(5);

        // Union: All unique elements from both sets.
        a.addAll(b);

        // Intersection: Common elements from both sets.
        a.retainAll(b);

        // Difference: Elements of A that are not present in B.
        a.removeAll(b);
    }
}
