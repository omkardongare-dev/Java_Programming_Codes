// LinkedHashMap in Hashing

import java.util.LinkedHashMap;

public class LinkedHashMapExample {

    public static void main(String[] args) {

        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        map.put("Apple", 50);
        map.put("Banana", 30);
        map.put("Orange", 20);

        System.out.println(map);
    }
}
