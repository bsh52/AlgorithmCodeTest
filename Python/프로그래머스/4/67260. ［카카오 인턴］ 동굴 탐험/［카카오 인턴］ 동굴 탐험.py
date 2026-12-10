from collections import deque


def solution(n, path, order):
    graph = [[] for _ in range(n)]

    for p in path:
        graph[p[0]].append(p[1])
        graph[p[1]].append(p[0])

    before = [-1] * n
    after = [-1] * n

    for o in order:
        after[o[0]] = o[1]
        before[o[1]] = o[0]

    if before[0] != -1:
        return False

    visited = [False] * n
    pending = [False] * n
    queue = deque()

    visited[0] = True
    queue.append(0)
    cnt = 0

    while queue:
        cur = queue.popleft()
        cnt += 1

        for nxt in graph[cur]:
            if visited[nxt]:
                continue
            if before[nxt] != -1 and not visited[before[nxt]]:
                pending[nxt] = True
                continue
            visited[nxt] = True
            queue.append(nxt)

        nxt = after[cur]
        if nxt != -1 and pending[nxt] and not visited[nxt]:
            visited[nxt] = True
            queue.append(nxt)

    return cnt == n