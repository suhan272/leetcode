
import java.util.*;

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges
        for (int[] edge : edges) {
            int start = edge[0];
            int end = edge[1];

            adj.get(start).add(end);
            adj.get(end).add(start);
        }

        boolean[] vis = new boolean[n];

        return dfs(adj, source, destination, vis);
    }

    boolean dfs(ArrayList<ArrayList<Integer>> adj, int node,
                int destination, boolean[] vis) {

        if (node == destination)
            return true;

        vis[node] = true;

        for (int neigh : adj.get(node)) {

            if (!vis[neigh]) {

                if (dfs(adj, neigh, destination, vis))
                    return true;
            }
        }

        return false;
    }
}
