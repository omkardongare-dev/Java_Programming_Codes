// Delete in Heap using Heapify (Max Heap, CBT)

public class DeleteInHeap {

    static class MaxHeap {
        int[] heap;
        int size;

        MaxHeap(int capacity) {
            heap = new int[capacity];
            size = 0;
        }

        // Insert element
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

        // Heapify (downward)
        private void heapify(int i) {
            int largest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < size && heap[left] > heap[largest])
                largest = left;

            if (right < size && heap[right] > heap[largest])
                largest = right;

            if (largest != i) {
                int temp = heap[i];
                heap[i] = heap[largest];
                heap[largest] = temp;
                heapify(largest);
            }
        }

        // Delete (remove max element)
        int deleteFromHeap() {
            if (size == 0) {
                System.out.println("Heap is empty");
                return -1;
            }

            int max = heap[0];
            heap[0] = heap[size - 1];
            size--;

            heapify(0); // restore heap property

            return max;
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

        h.printHeap();                       // 10 8 5 1 2
        System.out.println(h.deleteFromHeap()); // 10
        h.printHeap();                       // 8 2 5 1
    }
}
