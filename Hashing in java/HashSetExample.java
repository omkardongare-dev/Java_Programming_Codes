// HashSet in hashing

import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {

    public static void main(String[] args) {

        // Create HashSet
        HashSet<Integer> set = new HashSet<>();

        // add()
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // duplicate (ignored)

        System.out.println("HashSet: " + set);

        // contains()
        System.out.println("Contains 20? " + set.contains(20));

        // remove()
        set.remove(30);
        System.out.println("After removing 30: " + set);

        // size()
        System.out.println("Size of set: " + set.size());

        // isEmpty()
        System.out.println("Is set empty? " + set.isEmpty());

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

        // isEmpty after clear
        System.out.println("Is set empty now? " + set.isEmpty());
    }
}
