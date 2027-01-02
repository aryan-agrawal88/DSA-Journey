package basic.Basic_Package.LinkedHashSet_and_TreeSet_in_Java;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {

        TreeSet<Integer> treeSet = new TreeSet<>();

        treeSet.add(3);
        treeSet.add(1);
        treeSet.add(2);

        System.out.println(treeSet);
    }
}

/*
Method	Purpose	Output
first()	Smallest element	10
last()	Largest element	50
higher(30)	Strictly greater	40
lower(30)	Strictly smaller	20
ceiling(30)	Greater than or equal	30
floor(30)	Smaller than or equal	30
pollFirst()	Remove smallest	10
pollLast()	Remove largest	50
descendingSet()	Reverse-order view	[50, 40, 30, 20, 10]
*/