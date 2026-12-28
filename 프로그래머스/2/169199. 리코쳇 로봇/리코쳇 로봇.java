// bfs를 이용하여 최소 횟수 구하기 - queue
// boolean[][] visited으로 방문 관리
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
        
        // board를 이차원으로 만들기
        for (int i = 0; i< y; i++){
            boards[i] = board[i].split("");
        }
        
        // R 찾기
        int[] position = new int[3];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < y; i++){
            for (int j = 0; j < x; j++){
                if (boards[i][j].equals("R")){
                    position = new int[]{i, j, 0}; // y, x, cost
                    queue.addLast(position);
                    visited[i][j] = true;
                }
            }
        }
        
        // R: 출발, G:도착, 벽 or D: 정지
        while(!queue.isEmpty()){
            int[] current = queue.pollFirst();
            int cy = current[0];
            int cx = current[1];
            int cc = current[2];
            
            if (boards[cy][cx].equals("G")){
                return cc;
            }
            // 4방향으로 이동
            for (int i = 0; i < 4; i++){
                int ny = cy;
                int nx = cx;
                int nc = cc;
                
                // 벽이거나 D 일 때까지 이동
                while(ny + dy[i] >= 0 && ny + dy[i] < y && nx + dx[i] >= 0 && nx + dx[i] < x){
                    if (boards[ny + dy[i]][nx + dx[i]].equals("D")){
                        break;
                    }
                    ny = ny + dy[i];
                    nx = nx + dx[i];
                }
                
                position = new int[]{ny, nx, nc + 1};
                if (visited[ny][nx]){
                    continue;
                }
                
                queue.addLast(position);
                visited[ny][nx]=true; 
            }
        }
        return -1;
    }
    
}