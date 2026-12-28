import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.util.StringTokenizer;

// 방향이 4 방향이라는게 중요, rotate해도 세로일때만 공 쏟아짐
// push b 했을 때, 3번 상태(오른쪽 270도 회전)이면 공 바로 쏟아짐
// pop일때도 가림막 빠지면, 큐가 세로 방향일 때 공 쏟아짐

public class Main{
    static int ballCount = 0;
    static int wallCount = 0;
    static Deque<Integer> deque = new ArrayDeque<>();
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int direction = 0; // 0: 처음, 1: 오른쪽 90도 회전, 2: 오른쪽 180도 회전, 3: 오른쪽 270도 회전
        int removed = -1;
        
        int n =Integer.parseInt(br.readLine());
        
        for (int i = 0; i < n; i++){
            String command = br.readLine();

            switch(command){
                case "push b":
                    deque.addFirst(0);
                    ballCount++;
                    pourBallWhenRotate(direction);
                    break;
                case "push w":
                    deque.addFirst(1);
                    wallCount++;
                    break;
                case "pop":
                    if (!deque.isEmpty()){
                        removed = deque.removeLast();
                        minusBallOrWall(removed);
                    }
                    pourBallWhenRotate(direction);
                    break;
                case "rotate l":
                    direction = (direction + 3) % 4;
                    pourBallWhenRotate(direction);
                    break;
                case "rotate r":
                    direction = (direction + 1) % 4;
                    pourBallWhenRotate(direction);
                    break;
                case "count b":
                    System.out.println(ballCount);
                    break;
                case "count w":
                    System.out.println(wallCount);
                    break;
            }
        }
    }

    public static void minusBallOrWall(int removed){
        if (removed==0){
            ballCount--;
        }
        else if (removed==1){
            wallCount--;
        } else{
            throw new IllegalArgumentException("removed는 0과 1 중 하나의 값이어야 합니다.");
        }
    }

    public static void pourBallWhenRotate(int direction){
        int removed = -1;
        if (direction == 1){
            while(!deque.isEmpty() && deque.peekLast() == 0){
                removed = deque.removeLast();
                minusBallOrWall(removed);
            }
        } else if (direction == 3){
            while(!deque.isEmpty() && deque.peekFirst() == 0){
                removed = deque.removeFirst();
                minusBallOrWall(removed);
            }
        }
    }
}