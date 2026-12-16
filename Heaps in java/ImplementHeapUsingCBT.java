// Implement heap using CBT(complet binary tree)

import java.util.PriorityQueue;

public class ImplementHeapUsingCBT {

    static class MaxHeap {
        int[] heap;
        int size;

        MaxHeap(int capacity) {
            heap = new int[capacity];
            size = 0;
        }

        // Insert element (Heapify Up)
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

        // Remove max element (Heapify Down)
        int remove() {
            int max = heap[0];
            heap[0] = heap[size - 1];
            size--;

            int parent = 0;
            while (true) {
                int left = 2 * parent + 1;
                int right = 2 * parent + 2;
                int largest = parent;

                if (left < size && heap[left] > heap[largest])
                    largest = left;

                if (right < size && heap[right] > heap[largest])
                    largest = right;

                if (largest == parent)
                    break;

                int temp = heap[parent];
                heap[parent] = heap[largest];
                heap[largest] = temp;
                parent = largest;
            }
            return max;
        }

        // Get maximum element
        int peek() {
            return heap[0];
        }
    }

    public static void main(String[] args) {
        MaxHeap h = new MaxHeap(10);

        h.insert(5);
        h.insert(2);
        h.insert(8);
        h.insert(1);

        System.out.println(h.peek()); // 8
        System.out.println(h.remove()); // 8
        System.out.println(h.peek()); // 5
    }
}
