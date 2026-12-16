import java.util.*;
public class Solution {
    public long solution(int[][] land, int P, int Q) {
        int rows = land.length, cols = land[0].length;
        int n = rows * cols;
        int[] h = new int[n];

        int idx = 0;
        for (int[] row : land) {
            for (int v : row) {
                h[idx++] = v;
            }
        }
        Arrays.sort(h);

        long sum = 0;
        for (int i : h) {
            sum += i;
        }

        long cost = (sum - (long) h[0] * n) * Q;
        long answer = cost;

        for (int i = 1; i < n; i++) {
            long diff = h[i] - h[i - 1];
            if (diff == 0) continue;

            cost += diff * i * P - diff * (n - i) * Q;

            if (answer < cost) break;

            answer = Math.min(answer, cost);
        }

        return answer;
    }
}