import java.util.*;
import java.io.*;

public class Main{

    static int MAX = 100000;
    static int N, K;
    static int[] visited;
    static int[] cnt;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        visited = new int[MAX + 1];
        cnt = new int[MAX + 1];

        ArrayDeque<Integer> deque = new ArrayDeque<>();
        visited[N] = 1;
        cnt[N] = 1;
        deque.addLast(N);

        while(!deque.isEmpty()){
            int now = deque.pollFirst();
            int[] move = {now + 1, now - 1, now * 2};
            for(int next : move){
                if(next < 0 || next > MAX){
                    continue;
                }

                // 처음 방문하는 경우
                if(visited[next] == 0){
                    visited[next] = visited[now] + 1;
                    cnt[next] = cnt[now];
                    deque.addLast(next);
                } else if(visited[next] == visited[now] + 1){ // 이미 방문했어도 여기까지 오는 시간이 같은 경우 그 전까지 왔던 방법들을 계속 축적함.
                    cnt[next] += cnt[now];
                }
            }
        }

        System.out.println(visited[K] - 1);
        System.out.println(cnt[K]);
    }
}