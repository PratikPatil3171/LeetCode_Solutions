class Solution {
    public int findCenter(int[][] edges) {
        
    //   Map<Integer, Integer> freq = new HashMap<>();
    //     int n = edges.length + 1;

    //     for (int[] edge : edges) {
    //         freq.put(edge[0], freq.getOrDefault(edge[0], 0) + 1);
    //         freq.put(edge[1], freq.getOrDefault(edge[1], 0) + 1);
    //     }

    //     for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
    //         if (entry.getValue() == n - 1) {
    //             return entry.getKey();
    //         }
    //     }

    //     return -1;

        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        return edges[0][1];
    }
}