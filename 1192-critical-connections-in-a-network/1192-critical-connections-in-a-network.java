class Solution {

    private int timer = 1;

    private void dfs(int node, int parent, boolean[] visited, List<List<Integer>> adj, int[] time, int[] low, List<List<Integer>> bridges) {
        visited[node] = true;
        low[node] = time[node] = timer;
        timer++;

        for(int num: adj.get(node)) {
            if(num == parent)
                continue;

            if(!visited[num]) {
                dfs(num, node, visited, adj, time, low, bridges);
                low[node] = Math.min(low[node], low[num]);

                if(time[node] < low[num]) {
                    bridges.add(new ArrayList<>(Arrays.asList(node, num)));
                }
            }
            else {
                low[node] = Math.min(low[node], low[num]);
            }
        }
    }

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }

        for(List<Integer> list: connections) {
            int u = list.get(0);
            int v = list.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] time = new int[n];
        int[] low = new int[n];

        List<List<Integer>> bridges = new ArrayList<>();
        dfs(0, -1, new boolean[n], adj, time, low, bridges);

        return bridges;
    }
}