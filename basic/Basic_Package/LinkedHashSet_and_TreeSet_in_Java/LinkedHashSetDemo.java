
package basic.Basic_Package.LinkedHashSet_and_TreeSet_in_Java;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {

        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();

        linkedHashSet.add(1);
        linkedHashSet.add(2);
        linkedHashSet.add(3);

        System.out.println(linkedHashSet);
    }
}
