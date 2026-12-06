
import java.util.*;

class Solution {
    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(result);

        int[][] ans = new int[result.size()][2];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private void dfs(int node) {

        Stack<Integer> stack = graph.get(node);

        while (stack != null && !stack.isEmpty()) {

            int next = stack.pop();

            dfs(next);
            
            result.add(new int[]{node, next});
        }
    }
}
