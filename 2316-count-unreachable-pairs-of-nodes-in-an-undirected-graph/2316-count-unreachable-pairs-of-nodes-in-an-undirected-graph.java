class Solution {

    public long countPairs(int n, int[][] edges) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean vis[] = new boolean[n];

        long ans = 0;
        long remaining = n;

        // Find connected components
        for (int i = 0; i < n; i++) {

            if (!vis[i]) {

                long size = dfs(i, adj, vis);

                remaining -= size;

                ans += size * remaining;
            }
        }

        return ans;
    }

    long dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean vis[]) {

        vis[node] = true;

        long count = 1;

        for (int neighbour : adj.get(node)) {

            if (!vis[neighbour]) {
                count += dfs(neighbour, adj, vis);
            }
        }

        return count;
    }
}