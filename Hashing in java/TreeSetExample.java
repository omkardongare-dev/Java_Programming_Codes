// TreeSet in hashing

import java.util.TreeSet;
import java.util.Iterator;

public class TreeSetExample {

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        // add()
        set.add(30);
        set.add(10);
        set.add(20);
        set.add(10); // duplicate ignored

        System.out.println("TreeSet: " + set);

        // contains()
        System.out.println("Contains 20? " + set.contains(20));

        // remove()
        set.remove(10);
        System.out.println("After removing 10: " + set);

        // size()
        System.out.println("Size: " + set.size());

        // first() and last()
        System.out.println("First element: " + set.first());
        System.out.println("Last element: " + set.last());

        // higher() and lower()
        System.out.println("Higher than 20: " + set.higher(20));
        System.out.println("Lower than 20: " + set.lower(20));

        // Iteration using for-each
        System.out.println("Using for-each:");
        for (int val : set) {
            System.out.println(val);
        }

        // Iteration using Iterator
        System.out.println("Using Iterator:");
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // clear()
        set.clear();
        System.out.println("After clear(): " + set);

        // isEmpty()
        System.out.println("Is set empty? " + set.isEmpty());
    }
}
