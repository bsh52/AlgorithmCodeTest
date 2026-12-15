import java.util.*;

class Solution {
    int[][][] field;

    public int solution(int[][] board) {
        int n = board.length;
        field = new int[n][n][2];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(field[i][j], Integer.MAX_VALUE);
            }
        }

        int answer = dijkstra(n, board);
        return answer;
    }

    private int dijkstra(int n, int[][] board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(0, 0, 0, 1, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            int x1 = cur.x1, y1 = cur.y1, x2 = cur.x2, y2 = cur.y2, cost = cur.cost;
            int type = x1 == x2 ? 0 : 1;

            if (cost < field[x1][y1][type] || cost < field[x2][y2][type]) {
                field[x1][y1][type] = Math.min(field[x1][y1][type], cost);
                field[x2][y2][type] = Math.min(field[x2][y2][type], cost);
            } else {
                continue;
            }

            for (int i = 0; i < 4; i++) {
                int dx1 = x1 + dx[i];
                int dy1 = y1 + dy[i];
                int dx2 = x2 + dx[i];
                int dy2 = y2 + dy[i];

                if (dx1 < 0 || dx1 >= n || dy1 < 0 || dy1 >= n || dx2 < 0 || dx2 >= n || dy2 < 0 || dy2 >= n || board[dx1][dy1] == 1 || board[dx2][dy2] == 1) {
                    continue;
                }
                if (cost + 1 < field[dx1][dy1][type] || cost + 1 < field[dx2][dy2][type]) {
                    pq.offer(new Node(dx1, dy1, dx2, dy2, cost + 1));
                }
            }

            int rev = 1 - type;
            if (x1 == x2) {
                if (x2 - 1 >= 0 && board[x2 - 1][y2] == 0 && board[x2 - 1][y1] == 0 && (cost + 1 < field[x1][y1][rev] || cost + 1 < field[x2 - 1][y1][rev])) {
                    pq.offer(new Node(x1, y1, x2 - 1, y1, cost + 1));
                }
                if (x2 + 1 < n && board[x2 + 1][y2] == 0 && board[x2 + 1][y1] == 0 && (cost + 1 < field[x1][y1][rev] || cost + 1 < field[x2 + 1][y1][rev])) {
                    pq.offer(new Node(x1, y1, x2 + 1, y1, cost + 1));
                }
                if (x1 - 1 >= 0 && board[x1 - 1][y1] == 0 && board[x1 - 1][y2] == 0 && (cost + 1 < field[x2][y2][rev] || cost + 1 < field[x1 - 1][y2][rev])) {
                    pq.offer(new Node(x2 - 1, y2, x2, y2, cost + 1));
                }
                if (x1 + 1 < n && board[x1 + 1][y1] == 0 && board[x1 + 1][y2] == 0 && (cost + 1 < field[x2][y2][rev] || cost + 1 < field[x1 + 1][y2][rev])) {
                    pq.offer(new Node(x2 + 1, y2, x2, y2, cost + 1));
                }
            } else {
                if (y2 - 1 >= 0 && board[x2][y2 - 1] == 0 && board[x1][y2 - 1] == 0 && (cost + 1 < field[x1][y1][rev] || cost + 1 < field[x1][y2 - 1][rev])) {
                    pq.offer(new Node(x1, y1, x1, y2 - 1, cost + 1));
                }
                if (y2 + 1 < n && board[x2][y2 + 1] == 0 && board[x1][y2 + 1] == 0 && (cost + 1 < field[x1][y1][rev] || cost + 1 < field[x1][y2 + 1][rev])) {
                    pq.offer(new Node(x1, y1, x1, y2 + 1, cost + 1));
                }
                if (y1 - 1 >= 0 && board[x1][y1 - 1] == 0 && board[x2][y1 - 1] == 0 && (cost + 1 < field[x2][y2][rev] || cost + 1 < field[x1][y1 - 1][rev])) {
                    pq.offer(new Node(x2, y2 - 1, x2, y1, cost + 1));
                }
                if (y1 + 1 < n && board[x1][y1 + 1] == 0 && board[x2][y1 + 1] == 0 && (cost + 1 < field[x2][y2][rev] || cost + 1 < field[x1][y1 + 1][rev])) {
                    pq.offer(new Node(x2, y2 + 1, x2, y1, cost + 1));
                }
            }
        }

        return Math.min(field[n - 1][n - 1][0], field[n - 1][n - 1][1]);
    }

    class Node implements Comparable<Node> {
        int x1, y1, x2, y2, cost;

        public Node(int x1, int y1, int x2, int y2, int cost) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
            this.cost = cost;
        }

        @Override
        public int compareTo(Node o) {
            return this.cost - o.cost;
        }
    }
}