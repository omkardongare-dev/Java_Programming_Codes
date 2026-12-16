// Find Itinerary From Tickets Problem 
// You are given tickets (source → destination).
// Find the complete itinerary, starting city is the one which is never a destination.
// Tickets:
// Chennai → Bengaluru
// Mumbai  → Delhi
// Goa     → Chennai
// Delhi   → Goa
// Output: Mumbai → Delhi → Goa → Chennai → Bengaluru

import java.util.HashMap;
import java.util.Set;

public class FindItineraryFromTicketsProblem {   // O(n)

    public static void main(String[] args) {

        HashMap<String, String> tickets = new HashMap<>();

        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        // Find starting point
        String start = getStartPoint(tickets);

        // Print itinerary
        System.out.print(start);
        while (tickets.containsKey(start)) {
            String next = tickets.get(start);
            System.out.print(" -> " + next);
            start = next;
        }
    }

    // Function to find starting city
    public static String getStartPoint(HashMap<String, String> tickets) {

        HashMap<String, Boolean> isDestination = new HashMap<>();

        // Mark all destinations
        for (String dest : tickets.values()) {
            isDestination.put(dest, true);
        }

        // Source which is not a destination
        for (String src : tickets.keySet()) {
            if (!isDestination.containsKey(src)) {
                return src;
            }
        }

        return null;
    }
}
