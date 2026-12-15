
class Solution {

    public int findCircleNum(int[][] isConnected) {

        boolean[] vis = new boolean[isConnected.length];

        int pro = 0;

        for (int i = 0; i < isConnected.length; i++) {

            if (!vis[i]) {
                dfs(i, isConnected, vis);
                pro++;
            }
        }

        return pro;
    }

    void dfs(int node, int[][] isConnected, boolean[] vis) {

        vis[node] = true;

        for (int j = 0; j < isConnected.length; j++) {

            if (isConnected[node][j] == 1 && !vis[j]) {

                dfs(j, isConnected, vis);
            }
        }
    }
}
