// Insert in heap

import java.util.PriorityQueue;

public class InsertInHeap {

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
                    // swap
                    int temp = heap[parent];
                    heap[parent] = heap[child];
                    heap[child] = temp;

                    child = parent;
                } else {
                    break;
                }
            }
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

        h.printHeap(); // Output: 10 8 5 1 2
    }
}
