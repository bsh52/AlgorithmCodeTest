import java.util.*;

class Solution {
    int totalCnt = 0, result = Integer.MAX_VALUE;
    boolean[] cardList = new boolean[7];
    Point[][] cardPosition = new Point[7][2];
    int[][] map;

    public int solution(int[][] board, int r, int c) {
        map = board;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (map[i][j] == 0) continue;
                if (!cardList[map[i][j]]) {
                    cardList[map[i][j]] = true;
                    totalCnt++;
                    cardPosition[map[i][j]][0] = new Point(i, j, 0);
                } else {
                    cardPosition[map[i][j]][1] = new Point(i, j, 0);
                }
            }
        }

        dfs(0, 0, r, c);

        return result;
    }

    private void dfs(int ind, int tmpRes, int r, int c) {
        if (ind == totalCnt) {
            result = Math.min(result, tmpRes);
            return;
        }

        for (int i = 1; i <= 6; i++) {
            if (!cardList[i]) continue;
            Point first = cardPosition[i][0];
            Point second = cardPosition[i][1];

            int moveCnt1 = bfs(r, c, first.x, first.y) + bfs(first.x, first.y, second.x, second.y) + 2;
            int moveCnt2 = bfs(r, c, second.x, second.y) + bfs(second.x, second.y, first.x, first.y) + 2;

            cardList[i] = false;
            map[first.x][first.y] = 0;
            map[second.x][second.y] = 0;
            if (moveCnt1 < moveCnt2) {
                dfs(ind + 1, tmpRes + moveCnt1, second.x, second.y);
            } else {
                dfs(ind + 1, tmpRes + moveCnt2, first.x, first.y);
            }
            cardList[i] = true;
            map[first.x][first.y] = i;
            map[second.x][second.y] = i;
        }
    }

    private int bfs(int sx, int sy, int tx, int ty) {
        Queue<Point> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[4][4];
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        q.add(new Point(sx, sy, 0));
        visited[sx][sy] = true;

        while (!q.isEmpty()) {
            Point cur = q.poll();
            if (cur.x == tx && cur.y == ty) return cur.cost;

            for (int i = 0; i < 4; i++) {
                int X = cur.x + dx[i];
                int Y = cur.y + dy[i];
                if (X < 0 || X >= 4 || Y < 0 || Y >= 4 || visited[X][Y]) continue;
                visited[X][Y] = true;
                q.add(new Point(X, Y, cur.cost + 1));
            }
            for (int i = 0; i < 4; i++) {
                int X = cur.x;
                int Y = cur.y;
                while (true) {
                    X += dx[i];
                    Y += dy[i];
                    if (X == 4 || Y == 4 || X == -1 || Y == -1) {
                        X -= dx[i];
                        Y -= dy[i];
                        break;
                    }
                    if (map[X][Y] != 0) {
                        break;
                    }
                }
                if (visited[X][Y]) continue;
                visited[X][Y] = true;
                q.add(new Point(X, Y, cur.cost + 1));
            }
        }

        return -1;
    }

    class Point {
        int x, y, cost;

        public Point(int x, int y, int cost) {
            this.x = x;
            this.y = y;
            this.cost = cost;
        }
    }
}