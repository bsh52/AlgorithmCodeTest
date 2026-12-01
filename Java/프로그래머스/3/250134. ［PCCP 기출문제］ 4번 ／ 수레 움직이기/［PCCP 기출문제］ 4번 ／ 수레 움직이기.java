class Solution {
    int[][] maze;
    boolean[][] redVisited;
    boolean[][] blueVisited;

    int[] dx = {-1, 1, 0, 0};
    int[] dy = {0, 0, -1, 1};

    int[] redGoal;
    int[] blueGoal;

    int answer;

    public int solution(int[][] maze) {
        this.maze = maze;

        int n = maze.length;
        int m = maze[0].length;

        redVisited = new boolean[n][m];
        blueVisited = new boolean[n][m];

        int[] red = new int[2];
        int[] blue = new int[2];

        redGoal = new int[2];
        blueGoal = new int[2];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (maze[i][j] == 1) red = new int[]{i, j};
                if (maze[i][j] == 2) blue = new int[]{i, j};
                if (maze[i][j] == 3) redGoal = new int[]{i, j};
                if (maze[i][j] == 4) blueGoal = new int[]{i, j};
            }
        }

        redVisited[red[0]][red[1]] = true;
        blueVisited[blue[0]][blue[1]] = true;

        answer = Integer.MAX_VALUE;

        dfs(red[0], red[1], blue[0], blue[1], false, false, 0);

        return answer == Integer.MAX_VALUE ? 0 : answer;
    }

    private void dfs(int redX, int redY, int blueX, int blueY, boolean redDone, boolean blueDone, int count) {
        if (count >= answer) return;

        if (redDone && blueDone) {
            answer = Math.min(answer, count);
            return;
        }

        int redDirections = redDone ? 1 : 4;
        int blueDirections = blueDone ? 1 : 4;

        for (int d1 = 0; d1 < redDirections; d1++) {
            int nx = redDone ? redX : redX + dx[d1];
            int ny = redDone ? redY : redY + dy[d1];

            if (!redDone) {
                if (!isValid(nx,ny)) continue;
                if (redVisited[nx][ny]) continue;
            }

            for (int d2 = 0; d2 < blueDirections; d2++) {
                int nbx = blueDone ? blueX : blueX + dx[d2];
                int nby = blueDone ? blueY : blueY + dy[d2];

                if (!blueDone) {
                    if (!isValid(nbx, nby)) continue;
                    if (blueVisited[nbx][nby]) continue;
                }

                if (nx == nbx && ny == nby) continue;

                if (nx == blueX && ny == blueY && nbx == redX && nby == redY) continue;

                if (!redDone) redVisited[nx][ny] = true;
                if (!blueDone) blueVisited[nbx][nby] = true;

                dfs(nx, ny, nbx, nby, redDone || (nx == redGoal[0] && ny == redGoal[1]), blueDone || (nbx == blueGoal[0] && nby == blueGoal[1]), count + 1);

                if (!redDone) redVisited[nx][ny] = false;
                if (!blueDone) blueVisited[nbx][nby] = false;
            }
        }
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < maze.length && y >= 0 && y < maze[0].length && maze[x][y] != 5;
    }
}