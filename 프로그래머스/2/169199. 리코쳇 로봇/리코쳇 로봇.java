// bfs를 이용하여 최소 횟수 구하기 - queue
// boolean[][] visited으로 방문 관리
// board[y].charAt(x) == 'R' -> 이렇게 하면 이중 배열 안 만들고 사용 가능
// char은 primitive라 == 로 비교하고, 작은 따음표('') 사용
import java.util.*;
class Solution {
    public int solution(String[] board) {
        int answer = 0;
        int[] dx = {0,0,-1,1}; // 상,하,좌,우
        int[] dy = {-1,1,0,0};
        
        int x = board[0].length();
        int y = board.length;
        
        boolean[][] visited = new boolean[y][x];
        String[][] boards = new String[y][x];
        
        // R 찾기
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < y; i++){
            for (int j = 0; j < x; j++){
                if (board[i].charAt(j) == 'R'){
                    queue.add(new int[]{i, j, 0}); // y, x, cost
                    visited[i][j] = true;
                }
            }
        }
        
        // R: 출발, G:도착, 벽 or D: 정지
        while(!queue.isEmpty()){
            int[] current = queue.poll();
            int cy = current[0];
            int cx = current[1];
            int cost = current[2];
            
            if (board[cy].charAt(cx) == 'G'){
                return cost;
            }
            // 4방향으로 이동
            for (int i = 0; i < 4; i++){
                int ny = cy;
                int nx = cx;
                
                // 벽이거나 D 일 때까지 이동
                while(ny + dy[i] >= 0 && ny + dy[i] < y && nx + dx[i] >= 0 && nx + dx[i] < x && board[ny + dy[i]].charAt(nx + dx[i]) != 'D'){
                    ny += dy[i];
                    nx += dx[i];
                }
                
                if (visited[ny][nx]){
                    continue;
                }
                
                visited[ny][nx] = true; 
                queue.add(new int[]{ny,nx,cost+1});
            }
        }
        return -1;
    }
}