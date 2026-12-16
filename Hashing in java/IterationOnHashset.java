// Iteration On Hashset

import java.util.HashSet;
import java.util.Iterator;

public class IterationOnHashset {

    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);

        // 1️⃣ Using for-each loop
        System.out.println("Using for-each loop:");
        for (int val : set) {
            System.out.println(val);
        }

        // 2️⃣ Using Iterator
        System.out.println("\nUsing Iterator:");
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // 3️⃣ Using Java 8 forEach method
        System.out.println("\nUsing forEach() method:");
        set.forEach(val -> System.out.println(val));
    }
}
