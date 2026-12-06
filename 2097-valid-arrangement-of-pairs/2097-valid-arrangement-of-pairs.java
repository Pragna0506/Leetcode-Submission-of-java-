import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        // Step 1: Create adjacency list
        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        // Step 2: Store incoming and outgoing degrees
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 3: Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 4: Perform Hierholzer's Algorithm
        List<int[]> result = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                stack.push(graph.get(node).poll());
            } else {
                int last = stack.pop();

                if (!stack.isEmpty()) {
                    result.add(new int[]{stack.peek(), last});
                }
            }
        }

        // Step 5: Reverse the result
        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }
}