import java.util.*;
import java.util.regex.*;

class Solution {
    public int solution(String word, String[] pages) {
        List<Page> pageList = new ArrayList<>();
        Map<String, Page> pageMap = new HashMap<>();

        for (int i = 0; i < pages.length; i++) {
            Page p = new Page(pages[i], i, word);
            pageList.add(p);
            pageMap.put(p.url, p);
        }

        for (Page page : pageList) {
            double score = (double) page.basicScore / page.links.size();

            for (String link : page.links) {
                Page target = pageMap.get(link);

                if (target != null) {
                    target.linkScore += score;
                }
            }
        }

        int answer = 0;
        double score = -1;

        for (Page page : pageList) {
            page.matchScore = page.basicScore + page.linkScore;

            if (page.matchScore > score) {
                score = page.matchScore;
                answer = page.index;
            }
        }

        return answer;
    }

    class Page {
        String url;
        List<String> links;
        int basicScore;
        double linkScore;
        double matchScore;
        int index;

        public Page(String page, int index, String word) {
            String lowerPage = page.toLowerCase();
            String lowerWord = word.toLowerCase();
            this.url = getUrl(lowerPage);
            this.index = index;
            getLinks(lowerPage);
            findKeyWord(lowerPage, lowerWord);
        }

        private void findKeyWord(String page, String word) {
            Pattern pattern = Pattern.compile(
                    "<body>(.*?)</body>",
                    Pattern.DOTALL
            );

            Matcher matcher = pattern.matcher(page);

            String body = "";
            if (matcher.find()) {
                body = matcher.group(1);
            }

            for (String s : body.split("[^a-z]+")) {
                if (s.equals(word)) {
                    basicScore++;
                }
            }
        }

        private void getLinks(String page) {
            this.links = new ArrayList<>();

            Pattern pattern = Pattern.compile(
                    "<a href=\"(.*?)\""
            );
            Matcher matcher = pattern.matcher(page);
            while (matcher.find()) {
                links.add(matcher.group(1));
            }
        }

        private String getUrl(String page) {
            Pattern pattern = Pattern.compile(
                    "<meta property=\"og:url\" content=\"(.*?)\""
            );
            Matcher matcher = pattern.matcher(page);
            if (matcher.find()) {
                return matcher.group(1);
            }
            return null;
        }
    }
}