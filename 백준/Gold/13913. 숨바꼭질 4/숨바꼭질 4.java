import java.util.*;
import java.io.*;

public class Main{

    static int N, K;
    static int MAX = 100000;
    static int[] visited, prev;
    static List<Integer> moveList;

    static void find(int parent){
        if(prev[parent] == -1){
            return;
        }
        moveList.add(prev[parent]);
        find(prev[parent]);
    }


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        visited = new int[MAX + 1];
        prev = new int[MAX + 1];

        Arrays.fill(prev, -1);
        visited[N] = 1;
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.addLast(N);
        while(!deque.isEmpty()){
            int now = deque.pollFirst();
            int[] move = {now + 1, now - 1, now * 2};
            for(int next : move){
                if(next < 0 || next > MAX){
                    continue;
                }
                if(visited[next] == 0){
                    visited[next] = visited[now] + 1;
                    prev[next] = now;
                    deque.addLast(next);
                }
            }
        }

        moveList = new ArrayList<>();
        moveList.add(K);
        find(K);
        System.out.println(visited[K] - 1);
        for(int i = moveList.size() - 1; i >= 0; i--){
            System.out.print(moveList.get(i) + " ");
        }

    }
}