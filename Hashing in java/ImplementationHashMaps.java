// Implementation on hash maps

import java.util.LinkedList;

class MyHashMap<K, V> {

    // Node class for key-value pair
    static class Node<K, V> { // generic
        K key;
        V value;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private int capacity = 16; // default capacity
    private LinkedList<Node<K, V>>[] map; // N = map.length

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        map = new LinkedList[capacity];
    }

    // Hash function
    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Put element in HashMap
    public void put(K key, V value) {
        int index = hash(key);
        if (map[index] == null) {
            map[index] = new LinkedList<>();
        }

        // Check if key exists
        for (Node<K, V> node : map[index]) {
            if (node.key.equals(key)) {
                node.value = value; // update
                return;
            }
        }

        // Add new node
        map[index].add(new Node<>(key, value));
    }

    // Get element by key
    public V get(K key) {
        int index = hash(key);
        if (map[index] != null) {
            for (Node<K, V> node : map[index]) {
                if (node.key.equals(key))
                    return node.value;
            }
        }
        return null; // not found
    }

    // Remove element
    public void remove(K key) {
        int index = hash(key);
        if (map[index] != null) {
            map[index].removeIf(node -> node.key.equals(key));
        }
    }

    // Print all elements
    public void printMap() {
        for (int i = 0; i < capacity; i++) {
            if (map[i] != null) {
                for (Node<K, V> node : map[i]) {
                    System.out.println(node.key + " -> " + node.value);
                }
            }
        }
    }
}

public class ImplementationHashMaps {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("Apple", 50);
        map.put("Banana", 30);
        map.put("Orange", 20);

        System.out.println("Value for Apple: " + map.get("Apple")); // 50

        map.put("Apple", 100); // update
        System.out.println("After updating Apple: " + map.get("Apple")); // 100

        map.remove("Banana");
        System.out.println("After removing Banana:");
        map.printMap();
    }
}
