package basic.Basic_Package.HashSet_in_Java;
import java.util.HashSet;
public class HashSet_in_Java {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate value, will not be added
        System.out.println(set.add(40)); // Returns true, as 40 is added successfully
        System.out.println(set.add(20)); // Returns false, as 20 is already present
        System.out.println(set);
        System.out.println(set.contains(30)); // Returns true, as 30 is present in the set
        System.out.println(set.contains(100)); // Returns false, as 100 is not present in the set
        set.remove(20); // Removes 20 from the set

        System.out.println(set);

        /*
        Other important methods
        1. size(): Returns the number of elements in the HashSet.
        2. isEmpty(): Checks if the HashSet is empty.
        3. clear(): Removes all elements from the HashSet.
        4. iterator(): Returns an iterator to traverse the elements in the HashSet.
        5. toArray(): Converts the HashSet to an array.
        6. retainAll(Collection c): Retains only the elements in the HashSet that are contained in the specified collection.
        7. removeAll(Collection c): Removes from the HashSet all of its elements that are contained in the specified collection.
        8. containsAll(Collection c): Checks if the HashSet contains all elements in the specified collection.
        9. clone(): Creates a shallow copy of the HashSet.
        */
    }
}
