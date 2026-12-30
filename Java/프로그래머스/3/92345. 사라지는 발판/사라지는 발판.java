import java.util.*;

class Solution {
    int[] dx = {0, 0, 1, -1};
    int[] dy = {1, -1, 0, 0};
    public int solution(int[][] board, int[] aloc, int[] bloc) {
        Result result = search(board, aloc, bloc, 0);
        return result.cnt;
    }

    private Result search(int[][] board, int[] aloc, int[] bloc, int turn) {
        List<int[]> nextPosition;
        if (turn % 2 == 0) {
            nextPosition = getNextPosition(board, aloc);
        } else {
            nextPosition = getNextPosition(board, bloc);
        }

        if (nextPosition.isEmpty()) {
            return new Result(turn % 2 != 0, turn);
        }

        if (Arrays.equals(aloc, bloc)) {
            return new Result(turn % 2 == 0, turn + 1);
        }

        List<Integer> win = new ArrayList<>();
        List<Integer> lose = new ArrayList<>();

        if (turn % 2 == 0) {
            board[aloc[0]][aloc[1]] = 0;
            for (int[] ints : nextPosition) {
                int nx = ints[0];
                int ny = ints[1];

                Result result = search(board, new int[]{nx, ny}, bloc, turn + 1);
                if (result.isAWin) {
                    win.add(result.cnt);
                } else {
                    lose.add(result.cnt);
                }
            }
            board[aloc[0]][aloc[1]] = 1;
        } else {
            board[bloc[0]][bloc[1]] = 0;
            for (int[] ints : nextPosition) {
                int nx = ints[0];
                int ny = ints[1];

                Result result = search(board, aloc, new int[]{nx, ny}, turn + 1);
                if (!result.isAWin) {
                    win.add(result.cnt);
                } else {
                    lose.add(result.cnt);
                }
            }
            board[bloc[0]][bloc[1]] = 1;
        }

        if (!win.isEmpty()) {
            return new Result(turn % 2 == 0, Collections.min(win));
        } else {
            return new Result(turn % 2 != 0, Collections.max(lose));
        }
    }

    private List<int[]> getNextPosition(int[][] board, int[] loc) {
        List<int[]> nextPosition = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            int nx = loc[0] + dx[i];
            int ny = loc[1] + dy[i];

            if (nx < 0 || nx >= board.length || ny < 0 || ny >= board[0].length || board[nx][ny] == 0) {
                continue;
            }

            nextPosition.add(new int[]{nx, ny});
        }

        return nextPosition;
    }

    class Result {
        boolean isAWin;
        int cnt;

        public Result(boolean isAWin, int cnt) {
            this.isAWin = isAWin;
            this.cnt = cnt;
        }
    }
}