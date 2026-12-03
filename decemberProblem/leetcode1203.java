class Solution {

    class DSU {
        int[] parent;

        DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (x != parent[x])
                parent[x] = find(parent[x]);
            return parent[x];
        }

        void union(int a, int b) {
            a = find(a);
            b = find(b);
            if (a != b) parent[b] = a;
        }
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign new group IDs for items with group = -1
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Build graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Create graph edges
        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {

                // Item dependency
                itemGraph.get(before).add(i);
                itemIndegree[i]++;

                // Group dependency (only if different groups)
                if (group[i] != group[before]) {
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topo sort groups and items
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);

        if (groupOrder.isEmpty() || itemOrder.isEmpty()) return new int[0];

        // Bucket items by group
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Build final sorted list
        List<Integer> result = new ArrayList<>();
        for (int g : groupOrder) {
            if (groupedItems.containsKey(g)) {
                result.addAll(groupedItems.get(g));
            }
        }

        // Convert List<Integer> → int[] for LeetCode
        return result.stream().mapToInt(Integer::intValue).toArray();
    }


    // Standard Topological Sort
    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        List<Integer> output = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) q.offer(i);
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            output.add(node);

            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) q.offer(next);
            }
        }

        return output.size() == indegree.length ? output : new ArrayList<>();
    }
}
