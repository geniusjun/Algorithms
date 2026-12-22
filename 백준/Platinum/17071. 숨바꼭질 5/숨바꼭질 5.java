import java.util.*;
import java.io.*;

public class Main{

    static int N, K, turn;
    static boolean isMeet;
    static int MAX = 500000;
    static int[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        if(N == K){ // 같으면 바로 만남
            System.out.println(0);
            return;
        }
        visited = new int[2][MAX + 1];
        visited[0][N] = 1;
        isMeet = false;
        turn = 1;
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.addLast(N);

        while (!deque.isEmpty()) {
            K += turn;
            if(K > MAX){
                break;
            }
            if (visited[turn % 2][K] != 0) { // 앞으로 갔는데 홀/짝이 맞고, 만났다면 break
                isMeet = true;
                break;
            }

            int qSize = deque.size();
            for(int i = 0; i < qSize; i++){
                int now = deque.pollFirst();
                int[] move = {now + 1, now - 1, now * 2};
                for(int next : move){
                    if(next < 0 || next > MAX || visited[turn % 2][next] != 0){
                        continue;
                    }

                    if(next == K){
                        isMeet = true;
                        break;
                    }
                    visited[turn % 2][next] = 1;
                    deque.addLast(next);
                }
                if(isMeet){
                    break;
                }
            }
            if(isMeet) {
                break;
            }
            turn++;
        }

        if(isMeet){
            System.out.println(turn);
        } else{
            System.out.println(-1);
        }

    }
}