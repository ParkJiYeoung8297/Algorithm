// bfs로 풀기
// 방문 여부는 꼭 체크해야함!!! (메모리 초과)
import java.util.*;
class Solution {
    public int solution(int x, int y, int n) {
        boolean[] visited = new boolean[y+1];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{x,0}); // x, 횟수
        visited[x]=true;
        
        while(!queue.isEmpty()){
            int[] current = queue.poll();
            int cx = current[0];
            int cost = current[1];
            
            if (cx==y){
                return cost;
            }
            
            int[] next = {cx*3, cx*2,cx+n};
            
            for (int i = 0; i<3; i++){
                int nx = next[i];
                if (nx<=y && visited[nx]==false){
                    queue.add(new int[]{nx,cost+1});
                    visited[nx]=true;
                }
            }
        }
        return -1;
    }
}