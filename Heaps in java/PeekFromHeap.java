// peek from heap

import java.util.PriorityQueue;

public class PeekFromHeap {

    static class MaxHeap {
        int[] heap;
        int size;

        MaxHeap(int capacity) {
            heap = new int[capacity];
            size = 0;
        }

        // Insert element into heap (Heapify Up)
        void insert(int val) {
            heap[size] = val;
            int child = size;
            size++;

            while (child > 0) {
                int parent = (child - 1) / 2;

                if (heap[parent] < heap[child]) {
                    int temp = heap[parent];
                    heap[parent] = heap[child];
                    heap[child] = temp;
                    child = parent;
                } else {
                    break;
                }
            }
        }

        // Peek from heap
        int peekFromHeap() {
            if (size == 0) {
                System.out.println("Heap is empty");
                return -1;
            }
            return heap[0];
        }

        // Print heap
        void printHeap() {
            for (int i = 0; i < size; i++) {
                System.out.print(heap[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MaxHeap h = new MaxHeap(10);

        h.insert(5);
        h.insert(2);
        h.insert(8);
        h.insert(1);
        h.insert(10);

        h.printHeap();                     // 10 8 5 1 2
        System.out.println(h.peekFromHeap()); // 10
    }
}
