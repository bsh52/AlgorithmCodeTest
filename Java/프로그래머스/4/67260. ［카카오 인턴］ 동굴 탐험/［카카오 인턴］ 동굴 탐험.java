import java.util.*;

class Solution {
    public boolean solution(int n, int[][] path, int[][] order) {
        List<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] p : path) {
            graph[p[0]].add(p[1]);
            graph[p[1]].add(p[0]);
        }

        int[] before = new int[n];
        int[] after = new int[n];
        Arrays.fill(before, -1);
        Arrays.fill(after, -1);
        for (int[] o : order) {
            after[o[0]] = o[1];
            before[o[1]] = o[0];
        }

        if (before[0] != -1) return false;

        boolean[] visited = new boolean[n];
        boolean[] pending = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();

        visited[0] = true;
        queue.add(0);
        int count = 0;

        while (!queue.isEmpty()) {
            int cur = queue.poll();
            count++;

            for (int next : graph[cur]) {
                if (visited[next]) continue;

                if (before[next] != -1 && !visited[before[next]]) {
                    pending[next] = true;
                    continue;
                }
                visited[next] = true;
                queue.add(next);
            }

            int nxt = after[cur];
            if (nxt != -1 && pending[nxt] && !visited[nxt]) {
                visited[nxt] = true;
                queue.add(nxt);
            }
        }

        return count == n;
    }
}