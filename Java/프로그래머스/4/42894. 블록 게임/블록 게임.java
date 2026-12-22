import java.util.*;

class Solution {
    int n;
    int[][] board;
    public int solution(int[][] board) {
        this.n = board.length;
        this.board = board;
        int answer = 0;

        while (true) {
            boolean removed = false;
            boolean[][] visited = new boolean[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (board[i][j] == 0 || visited[i][j]) continue;

                    List<int[]> cells = bfs(i, j, visited);

                    if (canRemove(cells)) {
                        remove(cells);
                        answer++;
                        removed = true;
                        break;
                    }
                }

                if (removed) break;
            }

            if (!removed) break;
        }
        return answer;
    }

    private List<int[]> bfs(int startX, int startY, boolean[][] visited) {
        List<int[]> cells = new ArrayList<>();
        Queue<int[]> q = new ArrayDeque<>();

        int value = board[startX][startY];

        q.offer(new int[]{startX, startY});
        visited[startX][startY] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int x = cur[0];
            int y = cur[1];

            cells.add(new int[]{x, y});

            for (int d = 0; d < 4; d++) {
                int nx = x + dx[d];
                int ny = y + dy[d];

                if (nx < 0 || nx >= n || ny < 0 || ny >= n) continue;
                if (visited[nx][ny]) continue;
                if (board[nx][ny] != value) continue;

                visited[nx][ny] = true;
                q.offer(new int[]{nx, ny});
            }
        }

        return cells;
    }

    private boolean canRemove(List<int[]> cells) {
        if (cells.size() != 4) return false;

        int minX = n;
        int maxX = 0;
        int minY = n;
        int maxY = 0;

        for (int[] cell : cells) {
            minX = Math.min(minX, cell[0]);
            maxX = Math.max(maxX, cell[0]);
            minY = Math.min(minY, cell[1]);
            maxY = Math.max(maxY, cell[1]);
        }

        int height = maxX - minX + 1;
        int width = maxY - minY + 1;

        if (height * width != 6) return false;

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                if (board[x][y] != 0) {
                    boolean isSame = false;

                    for (int[] cell : cells) {
                        if (cell[0] == x && cell[1] == y) {
                            isSame = true;
                            break;
                        }
                    }

                    if (!isSame) return false;
                    continue;
                }

                for (int r = 0; r < x; r++) {
                    if (board[r][y] != 0) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private void remove(List<int[]> cells) {
        for (int[] cell : cells) {
            board[cell[0]][cell[1]] = 0;
        }
    }
}