// HashMap Operations in java

import java.util.HashMap;

public class HashMapOperations {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> map = new HashMap<>();

        // 2. Insert elements (put)
        map.put("Apple", 50);
        map.put("Banana", 30);
        map.put("Orange", 20);

        System.out.println("HashMap: " + map);

        // 3. Access element (get)
        System.out.println("Value for Apple: " + map.get("Apple"));
        System.out.println("Value for Mango: " + map.get("Mango"));

        // 4. Check key existence (containsKey)
        System.out.println("Contains Banana? " + map.containsKey("Banana"));
        System.out.println("Contains Mango? " + map.containsKey("Mango"));

        // 5. Check value existence (containsValue)
        System.out.println("Contains value 20? " + map.containsValue(20));

        // 6. Remove element
        map.remove("Orange");
        System.out.println("After removing Orange: " + map);

        // 7. Update element (put)
        map.put("Apple", 100);
        System.out.println("After updating Apple: " + map);

        // 8. Size of HashMap
        System.out.println("Size of map: " + map.size());

        // 9. Iterate using keySet()
        System.out.println("Iterating using keySet:");
        for (String key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }

        // 10. Iterate using entrySet()
        System.out.println("Iterating using entrySet:");
        for (var entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 11. Clear all elements
        map.clear();
        System.out.println("After clear: " + map);
    }
}

