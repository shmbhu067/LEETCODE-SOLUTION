class Solution {
    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pb] = pa;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        // Step 1: Initialize DSU
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect indices
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b);
        }

        // Step 3: Group indices by their root
        Map<Integer, List<Integer>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            groups.putIfAbsent(root, new ArrayList<>());
            groups.get(root).add(i);
        }

        // Step 4: Build answer
        char[] result = s.toCharArray();

        for (List<Integer> indices : groups.values()) {

            // Get characters belonging to this component
            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            // Sort indices and characters
            Collections.sort(indices);
            Collections.sort(chars);

            // Assign smallest characters to smallest indices
            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
}