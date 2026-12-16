// Near by cars Problem
// we are given N points in 2D plane which are locations of N cars.
// if we are at tha origin, print the nearest K cars.
// co(3,3) c1(5,-1) c2(-2,4)   k=2    
// ans= co and c2

import java.util.PriorityQueue;

public class NearbycarsProblem {

    // Car class
    static class Car {
        int x, y;
        int distSq;
        int id;

        Car(int id, int x, int y) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.distSq = x * x + y * y;
        }
    }

    public static void main(String[] args) {

        int[][] cars = { {3, 3}, {5, -1}, {-2, 4} };
        int k = 2;

        // Min Heap based on distance
        PriorityQueue<Car> pq = new PriorityQueue<>(
            (a, b) -> a.distSq - b.distSq
        );

        // Add all cars
        for (int i = 0; i < cars.length; i++) {
            pq.add(new Car(i, cars[i][0], cars[i][1]));
        }

        // Print K nearest cars
        for (int i = 0; i < k; i++) {
            Car c = pq.remove();
            System.out.println("c" + c.id);
        }
    }
}
