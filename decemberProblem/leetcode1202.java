class Solution {

    class DSU {
        int[] parent;

        DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (x != parent[x])
                parent[x] = find(parent[x]);
            return parent[x];
        }

        void union(int a, int b) {
            a = find(a);
            b = find(b);
            if (a != b)
                parent[b] = a;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);

        // Step 1: Build DSU (Union-Find)
        for (List<Integer> p : pairs) {
            dsu.union(p.get(0), p.get(1));
        }

        // Step 2: Map root -> list of indices in that connected component
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] result = new char[n];

        // Step 3: For each component: sort indices & chars
        for (List<Integer> comp : groups.values()) {

            // Sort indices
            Collections.sort(comp);

            // Extract characters
            List<Character> chars = new ArrayList<>();
            for (int idx : comp) {
                chars.add(s.charAt(idx));
            }

            // Sort characters
            Collections.sort(chars);

            // Put sorted chars into sorted indices
            for (int i = 0; i < comp.size(); i++) {
                result[comp.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
}
