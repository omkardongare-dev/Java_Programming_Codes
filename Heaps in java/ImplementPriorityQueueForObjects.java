// Implement Priority Queue for Object in JCF

import java.util.Comparator;
import java.util.PriorityQueue;

class Student {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class ImplementPriorityQueueForObjects {

    public static void main(String[] args) {

        // Max Heap based on marks
        PriorityQueue<Student> pq = new PriorityQueue<>(
                (a, b) -> b.marks - a.marks);

        pq.add(new Student("Omkar", 85));
        pq.add(new Student("Rahul", 92));
        pq.add(new Student("Amit", 78));
        pq.add(new Student("Sneha", 88));

        while (!pq.isEmpty()) {
            Student s = pq.peek(); // O(1)
            System.out.println(s.name + " " + s.marks);
            pq.remove(); // O(log n)
        }
    }
}
