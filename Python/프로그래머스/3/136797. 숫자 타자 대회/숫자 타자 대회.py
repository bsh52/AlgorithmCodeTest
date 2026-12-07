def solution(numbers):
    d = (
        (1, 7, 6, 7, 5, 4, 5, 3, 2, 3),
        (7, 1, 2, 4, 2, 3, 5, 4, 5, 6),
        (6, 2, 1, 2, 3, 2, 3, 5, 4, 5),
        (7, 4, 2, 1, 5, 3, 2, 6, 5, 4),
        (5, 2, 3, 5, 1, 2, 4, 2, 3, 5),
        (4, 3, 2, 3, 2, 1, 2, 3, 2, 3),
        (5, 5, 3, 2, 4, 2, 1, 5, 3, 2),
        (3, 4, 5, 6, 2, 3, 5, 1, 2, 4),
        (2, 5, 4, 5, 3, 2, 3, 2, 1, 2),
        (3, 6, 5, 4, 5, 3, 2, 4, 2, 1),
    )

    dp = [[float("inf")] * 10 for _ in range(10)]

    dp[4][6] = 0

    for i in range(len(numbers)):
        target = int(numbers[i])
        nxt = [[float("inf")] * 10 for _ in range(10)]

        for left in range(10):
            for right in range(10):
                if dp[left][right] == float("inf"):
                    continue

                cost = dp[left][right]

                if target != right:
                    nxt[target][right] = min(nxt[target][right], cost + d[left][target])

                if target != left:
                    nxt[left][target] = min(nxt[left][target], cost + d[right][target])

        dp = nxt

    answer = float("inf")

    for left in range(10):
        for right in range(10):
            answer = min(answer, dp[left][right])

    return answer