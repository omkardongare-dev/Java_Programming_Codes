// Garbage Collection in Java

class Student {
    String name;

    Student(String name) {
        this.name = name;
        System.out.println(name + " object created");
    }

    // finalize() is deprecated but used for learning
    @Override
    protected void finalize() throws Throwable {
        System.out.println(name + " object destroyed by Garbage Collector");
    }
}

public class GarbageCollection {

    public static void main(String[] args) {
        Student s1 = new Student("Omkar");
        Student s2 = new Student("Jaydeep");

        // Making objects eligible for GC
        s1 = null;
        s2 = null;

        // Requesting Garbage Collection
        System.gc();

        System.out.println("End of main method");
    }
}
