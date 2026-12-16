// Linked HashSet in hashing

import java.util.LinkedHashSet;
import java.util.Iterator;

public class LinkedHashSetExample {

    public static void main(String[] args) {

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        // add()
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20); // duplicate ignored

        System.out.println("LinkedHashSet: " + set);

        // contains()
        System.out.println("Contains 20? " + set.contains(20));

        // remove()
        set.remove(10);
        System.out.println("After removing 10: " + set);

        // size()
        System.out.println("Size: " + set.size());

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
