// 완전 탐색 DFS로 A,B,C 파이프 선택하는 경우 고려하고,
// 감염시킬 때는 BFS로 노드 탐색해서, 연달아 감염도 고려해야함
import java.util.*;
class Solution {
    public int solution(int n, int infection, int[][] edges, int k) {
        int answer = 0;
        HashMap<Integer, ArrayList<int[]>> pipe = new HashMap<>();
        
        for(int i = 1; i<=3; i++){
            pipe.put(i,new ArrayList<int[]>());
        }
        for(int[] edge : edges){
            pipe.get(edge[2]).add(new int[]{edge[0], edge[1]});
        }
        
        Deque<int[]> stack = new ArrayDeque<>();
        int[] array = new int[n+1];
        array[infection] = 1; // 감염 = 1
        stack.push(array); // index 0 은 횟수, 뒤는 감염 배열
        
        while(!stack.isEmpty()){
            int[] current = stack.pop();
            int repeat = current[0];
            
            if(repeat==k){
                int infected = 0;
                for(int i=1; i < current.length; i++){
                    if(current[i]==1){
                        infected++;
                    }
                }
                answer = Math.max(answer,infected);
                continue;
            }
            
            for (int i = 1; i<=3; i++){
                int[] candidate = current.clone();
                candidate[0]++;
                
                // 감염된 파이프랑 연결되어있으면 감염
                // 근데 새로 감염된 파이프에 연결된게 있으면 또 감염이라 bfs해서 탐색해야함
                ArrayList<int[]> connected_edges = pipe.get(i);
                bfs(candidate, connected_edges);

                stack.push(candidate);
            }
                
        }
        
        return answer;
    }
    
    public static void bfs(int[] candidate, ArrayList<int[]> connected_edges){
        Queue<Integer> queue = new ArrayDeque<>();
        
        // 감염 노드 큐에 추가하기
        for(int i = 1; i<candidate.length;i++){
            if (candidate[i]==1){
                queue.offer(i);
            }
        }
        
        while(!queue.isEmpty()){
            int node = queue.poll();
            for(int[] ce : connected_edges){
                if(ce[0]==node && candidate[ce[1]]!=1){
                    candidate[ce[1]]=1;
                    queue.offer(ce[1]);
                }
                if(ce[1]==node && candidate[ce[0]]!=1){
                    candidate[ce[0]]=1;
                    queue.offer(ce[0]);
                }
            }
        }
    }
}