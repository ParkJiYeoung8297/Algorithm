// 같은 영역: 상하좌우로 이어져있음 + 같은 숫자
// count 처리 주의
import java.util.*;
class Solution {
    static int[] dx = {0,0,-1,1}; // 상하좌우
    static int[] dy = {-1,1,0,0};
    static int[] answer; // 영역 개수, 가장 큰 영역 칸 개수
    static boolean[][] visited;
    
    public int[] solution(int m, int n, int[][] picture) {
        answer = new int[]{0, 0}; // static 변수는 이전 값이 남아있을 수 있어서 초기화 해줘야함
        visited = new boolean[m][n];
        
        for(int y = 0; y < m; y++){
            for(int x = 0; x < n; x++){
                // 빈칸이면 pass
                if(picture[y][x]==0 || visited[y][x]==true){
                    visited[y][x]=true;
                    continue;
                }
                
                dfs(y,x,m,n,picture);
                answer[0]++;
            }
        }
        return answer;
    }
    
    public static void dfs(int y, int x, int m, int n,int[][] picture){
        Deque<int[]> stack = new ArrayDeque<>();
        int colorNum = picture[y][x];
        int count = 0;
        
        stack.push(new int[]{y,x}); // y, x, 칸 개수
        visited[y][x]=true;

        while(!stack.isEmpty()){
            int[] current = stack.pop();
            int cy = current[0];
            int cx = current[1];
            count++;
            
            // 네 방향 탐색
            for(int i = 0; i < 4; i++){
                int ny = cy+dy[i];
                int nx = cx+dx[i];
                if(ny>=0 && ny<m && nx>=0 && nx<n && visited[ny][nx]==false && picture[ny][nx]==colorNum){
                        stack.push(new int[]{ny,nx});
                        visited[ny][nx]=true;
                }
            }
        }
        answer[1] = Math.max(answer[1], count);
    }
}