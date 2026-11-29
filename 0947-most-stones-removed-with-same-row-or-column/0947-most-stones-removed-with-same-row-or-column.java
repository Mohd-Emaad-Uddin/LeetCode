class DisjointSet {
    int n;
    int[] parent;
    int[] size;

    public DisjointSet(int n) {
        this.n = n;
        parent = new int[n];
        size = new int[n];

        for(int i=0; i<n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if(parent[x] == x)
            return x;
        
        return parent[x] = find(parent[x]);
    }

    public void unionBySize(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if(parA == parB)
            return;

        if(size[parA] >= size[parB]) {
            parent[parB] = parA;
            size[parA] += size[parB];
        }
        else {
            parent[parA] = parB;
            size[parB] += size[parA];
        }
    }
}

class Solution {
    public int removeStones(int[][] stones) {
        int n = stones.length;
        int maxRow = 0, maxCol = 0;
        for(int[] arr: stones) {
            maxRow = Math.max(maxRow, arr[0]);
            maxCol = Math.max(maxCol, arr[1]);
        }

        DisjointSet dsu = new DisjointSet(maxRow + maxCol + 2);
        for(int i=0; i<n; i++) {
            int nodeRow = stones[i][0];
            int nodeCol = stones[i][1] + maxRow + 1;
            dsu.unionBySize(nodeRow, nodeCol);
        }

        Set<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++) {
            int row = stones[i][0];
            set.add(dsu.find(row));
        }

        return n - set.size();
    }
}