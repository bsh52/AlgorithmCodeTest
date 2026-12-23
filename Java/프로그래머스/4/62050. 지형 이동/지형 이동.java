import java.util.*;

class Solution {
    public int solution(int[][] land, int height) {
        int answer = 0;
        int n = land.length;
        boolean[][] visited = new boolean[n][n];
        
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> a.cost - b.cost);
        
        pq.offer(new Node(0, 0, 0));
        
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        
        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            
            if (visited[cur.x][cur.y]) {
                continue;
            }
            
            visited[cur.x][cur.y] = true;
            answer += cur.cost;
            
            for (int i = 0; i < 4; i++) {
                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];
                
                if (nx < 0 || nx >= n || ny < 0 || ny >= n || visited[nx][ny]) {
                    continue;
                }
                
                int cost = Math.abs(land[nx][ny] - land[cur.x][cur.y]);
                
                if (cost > height) {
                    pq.offer(new Node(nx, ny, cost));
                } else {
                    pq.offer(new Node(nx, ny, 0));
                }
            }
        }
        return answer;
    }
    
    class Node {
        int x, y, cost;
        
        Node(int x, int y, int cost) {
            this.x = x;
            this.y = y;
            this.cost = cost;
        }
    }
}