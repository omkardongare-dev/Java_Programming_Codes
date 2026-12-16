// ArrayList in java

import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {
        // className objectname = new className();
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        list.add(1); // O(1)
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(1, 9); // O(n)

        System.out.println(list);

        // Get operation
        int element = list.get(2); // O(1)
        System.out.println(element);

        // remove element
        list.remove(3); // O(n)
        System.out.println(list);

        // set element at index
        list.set(2, 10); // O(n)
        System.out.println(list);

        // contains elements
        System.out.println(list.contains(1)); // O(n)
        System.out.println(list.contains(11));
    }
}
