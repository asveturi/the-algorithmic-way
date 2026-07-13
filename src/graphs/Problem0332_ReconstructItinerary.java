package graphs;

import java.util.*;

/**
 * LeetCode 332: Reconstruct Itinerary
 * Category: Graphs
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * Backtracking DFS. We construct a graph represented as an adjacency list. We then perform a backtracking search
 * to find all possible itineraries that use every ticket exactly once. We collect all complete itineraries,
 * sort them lexicographically, and return the smallest one. This approach explores all permutations of paths,
 * resulting in factorial time complexity in the worst case.
 *
 * Optimal Algorithm:
 * Hierholzer's Algorithm for finding an Eulerian Path. Since the itinerary must use every ticket (edge) exactly once
 * and starts from "JFK", this is an Eulerian path problem. We build the graph using a Map of PriorityQueues
 * so that we always visit the lexicographically smallest destination first. We perform a DFS. When we reach a node
 * with no outgoing edges left, we append it to the result. After the DFS completes, we reverse the result to get the
 * correct order.
 */
public class Problem0332_ReconstructItinerary {

    /**
     * Brute Force Approach: Backtracking DFS to find all valid itineraries, then finding the lexicographically smallest one.
     * Time Complexity: O(E!) in the worst case where E is the number of tickets.
     * Space Complexity: O(V + E) to store the graph and the recursion stack.
     */
    public List<String> findItineraryBruteForce(List<List<String>> tickets) {
        Map<String, List<String>> adj = new HashMap<>();
        Map<String, boolean[]> visited = new HashMap<>();
        int totalTickets = tickets.size();

        for (List<String> ticket : tickets) {
            adj.computeIfAbsent(ticket.get(0), k -> new ArrayList<>()).add(ticket.get(1));
        }

        // Sort destinations to try lexicographically smaller ones first
        for (String src : adj.keySet()) {
            Collections.sort(adj.get(src));
            visited.put(src, new boolean[adj.get(src).size()]);
        }

        List<String> current = new ArrayList<>();
        current.add("JFK");
        List<List<String>> allItineraries = new ArrayList<>();

        dfsBacktrack("JFK", adj, visited, current, totalTickets, allItineraries);

        if (allItineraries.isEmpty()) {
            return new ArrayList<>();
        }

        // Sort all itineraries lexicographically and return the first one
        allItineraries.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                int cmp = a.get(i).compareTo(b.get(i));
                if (cmp != 0) return cmp;
            }
            return Integer.compare(a.size(), b.size());
        });

        return allItineraries.get(0);
    }

    private void dfsBacktrack(String src, Map<String, List<String>> adj, Map<String, boolean[]> visited,
                              List<String> current, int totalTickets, List<List<String>> allItineraries) {
        if (current.size() == totalTickets + 1) {
            allItineraries.add(new ArrayList<>(current));
            return;
        }

        List<String> dests = adj.get(src);
        if (dests == null) return;

        boolean[] visitedEdges = visited.get(src);
        for (int i = 0; i < dests.size(); i++) {
            if (!visitedEdges[i]) {
                visitedEdges[i] = true;
                current.add(dests.get(i));
                dfsBacktrack(dests.get(i), adj, visited, current, totalTickets, allItineraries);
                current.remove(current.size() - 1);
                visitedEdges[i] = false;
            }
        }
    }

    /**
     * Optimal Approach: Hierholzer's Algorithm (Eulerian Path).
     * Time Complexity: O(E * log E) because we sort the outgoing edges using PriorityQueue.
     * Space Complexity: O(V + E) for the adjacency list and the recursion stack.
     */
    public List<String> findItineraryOptimal(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();
        for (List<String> ticket : tickets) {
            adj.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).add(ticket.get(1));
        }

        LinkedList<String> itinerary = new LinkedList<>();
        dfsEuler("JFK", adj, itinerary);
        return itinerary;
    }

    private void dfsEuler(String src, Map<String, PriorityQueue<String>> adj, LinkedList<String> itinerary) {
        PriorityQueue<String> pq = adj.get(src);
        while (pq != null && !pq.isEmpty()) {
            String dest = pq.poll();
            dfsEuler(dest, adj, itinerary);
        }
        itinerary.addFirst(src);
    }

    public static void main(String[] args) {
        Problem0332_ReconstructItinerary solver = new Problem0332_ReconstructItinerary();

        List<List<String>> tickets = new ArrayList<>();
        tickets.add(Arrays.asList("MUC", "LHR"));
        tickets.add(Arrays.asList("JFK", "MUC"));
        tickets.add(Arrays.asList("SFO", "SJC"));
        tickets.add(Arrays.asList("LHR", "SFO"));

        System.out.println("Reconstruct Itinerary Test Case:");
        System.out.println("Tickets: " + tickets);

        List<String> bruteResult = solver.findItineraryBruteForce(tickets);
        System.out.println("Brute Force Result: " + bruteResult);

        List<String> optimalResult = solver.findItineraryOptimal(tickets);
        System.out.println("Optimal Result: " + optimalResult);
    }
}
