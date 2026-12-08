def solution(maze):
    dx = (-1, 1, 0, 0)
    dy = (0, 0, -1, 1)

    n = len(maze)
    m = len(maze[0])

    red_visited = [[False] * m for _ in range(n)]
    blue_visited = [[False] * m for _ in range(n)]

    red = [0, 0]
    blue = [0, 0]
    red_goal = [0, 0]
    blue_goal = [0, 0]

    for i in range(n):
        for j in range(m):
            if maze[i][j] == 1:
                red = [i, j]
            if maze[i][j] == 2:
                blue = [i, j]
            if maze[i][j] == 3:
                red_goal = [i, j]
            if maze[i][j] == 4:
                blue_goal = [i, j]

    red_visited[red[0]][red[1]] = True
    blue_visited[blue[0]][blue[1]] = True

    answer = float("inf")

    def dfs(red_x, red_y, blue_x, blue_y, red_done, blue_done, cnt):
        nonlocal answer

        if cnt >= answer:
            return

        if red_done and blue_done:
            answer = min(answer, cnt)
            return

        red_directions = 1 if red_done else 4
        blue_directions = 1 if blue_done else 4

        for d1 in range(red_directions):
            nx = red_x if red_done else red_x + dx[d1]
            ny = red_y if red_done else red_y + dy[d1]

            if not red_done:
                if not is_valid(nx, ny):
                    continue
                if red_visited[nx][ny]:
                    continue

            for d2 in range(blue_directions):
                nbx = blue_x if blue_done else blue_x + dx[d2]
                nby = blue_y if blue_done else blue_y + dy[d2]

                if not blue_done:
                    if not is_valid(nbx, nby):
                        continue
                    if blue_visited[nbx][nby]:
                        continue

                if nx == nbx and ny == nby:
                    continue

                if nx == blue_x and ny == blue_y and nbx == red_x and nby == red_y:
                    continue

                if not red_done:
                    red_visited[nx][ny] = True
                if not blue_done:
                    blue_visited[nbx][nby] = True

                dfs(
                    nx,
                    ny,
                    nbx,
                    nby,
                    red_done or (nx == red_goal[0] and ny == red_goal[1]),
                    blue_done or (nbx == blue_goal[0] and nby == blue_goal[1]),
                    cnt + 1,
                )

                if not red_done:
                    red_visited[nx][ny] = False
                if not blue_done:
                    blue_visited[nbx][nby] = False

    def is_valid(x, y):
        return x >= 0 and x < n and y >= 0 and y < m and maze[x][y] != 5

    dfs(red[0], red[1], blue[0], blue[1], False, False, 0)

    return 0 if answer == float("inf") else answer