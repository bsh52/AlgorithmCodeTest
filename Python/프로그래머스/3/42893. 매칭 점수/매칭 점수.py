import re


def solution(word, pages):
    word = word.lower()
    scores = {}

    for i, page in enumerate(pages):
        page = page.lower()
        url = re.search(r'<meta property.+content="(https://.*)"/>', page).group(1)
        links = re.findall(r'<a href="(.*?)">', page)
        body = re.search(r"<body>(.*?)</body>", page, re.DOTALL).group(1)
        basic = re.split(r"[^a-z]+", body).count(word)
        scores[url] = [i, basic, links]

    link_score = {url: 0 for url in scores}

    for url, (idx, basic, links) in scores.items():
        for link in links:
            if link in link_score:
                link_score[link] += basic / len(links)

    best = min(
        scores.items(), key=lambda kv: (-(kv[1][1] + link_score[kv[0]]), kv[1][0])
    )

    return best[1][0]