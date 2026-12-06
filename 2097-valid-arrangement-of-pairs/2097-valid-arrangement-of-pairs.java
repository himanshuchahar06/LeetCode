class Solution {

    Map<Integer, Deque<Integer>> adj = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph
        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        Collections.reverse(path);

        // Convert node path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node) {

        Deque<Integer> edges = adj.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.pollLast();

            dfs(next);
        }

        path.add(node);
    }
}