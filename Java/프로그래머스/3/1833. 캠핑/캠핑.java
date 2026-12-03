import java.util.*;

class Solution {
    public int solution(int n, int[][] data) {
        Arrays.sort(data, (a, b) -> Integer.compare(a[0], b[0]));

        int answer = count(n, data);
        for (int[] d : data) {
            d[1] = -d[1];
        }
        answer += count(n, data);
        return answer;
    }

    private int count(int n, int[][] p) {
        int answer = 0;
        for (int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            int pend = Integer.MAX_VALUE;
            int lastX = Integer.MIN_VALUE;
            boolean first = true;

            for (int j = i + 1; j < n; j++) {
                if (p[j][0] == p[i][0]) {
                    continue;
                }
                if (first || p[j][0] != lastX) {
                    min = Math.min(min, pend);
                    pend = Integer.MAX_VALUE;
                    lastX = p[j][0];
                    first = false;
                }
                if (p[j][1] <= p[i][1]) {
                    continue;
                }
                if (p[j][1] <= min) {
                    answer++;
                }
                pend = Math.min(pend, p[j][1]);
            }

        }
        return answer;
    }
}