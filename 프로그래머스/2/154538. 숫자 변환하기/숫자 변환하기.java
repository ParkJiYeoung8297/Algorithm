// bfs나 dp로 풀 수 있는데, dp도 연습해보기
// bfs 풀때는 방문 여부는 꼭 체크해야함!!! (메모리 초과 때문)
import java.util.*;
class Solution {
    public int solution(int x, int y, int n) {
        int[] dp = new int[y+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        
        dp[x] = 0;
        
        for (int i=x; i<=y; i++){
            // 도달 못하는 곳은 건너뛰기
            if(dp[i]==Integer.MAX_VALUE){
                continue;
            }
            
            if (i*3<=y){
                dp[i*3]=Math.min(dp[i*3], dp[i]+1);
            }
            if (i*2<=y){
                dp[i*2]=Math.min(dp[i*2],dp[i]+1);
            }
            if (i+n<=y){
                dp[i+n]=Math.min(dp[i+n],dp[i]+1);
            }
        }
        
        if (dp[y]==Integer.MAX_VALUE){
            return -1;
        }
        
        return dp[y];
    }
}