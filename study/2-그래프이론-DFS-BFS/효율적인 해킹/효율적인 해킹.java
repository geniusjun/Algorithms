import java.util.*;
import java.io.*;

public class 효율적인 해킹{

    static int N, M, max, cnt;
    static List<Integer>[] adjList;
    static List<Integer> list;
    static int[] visited;

    static void dfs(int here){
        if(adjList[here].isEmpty()){
            return;
        }
        for(int i = 0; i < adjList[here].size(); i++){
            int there = adjList[here].get(i);
            if(visited[there] == 1){
                continue;
            }
            visited[there] = 1;
            cnt++;
            dfs(there);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        adjList = new ArrayList[N + 1];
        for(int i = 0; i < N + 1; i++){
            adjList[i] = new ArrayList<>();
        }

        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            int child = Integer.parseInt(st.nextToken());
            int parent = Integer.parseInt(st.nextToken());
            adjList[parent].add(child);
        }
        max = Integer.MIN_VALUE;
        list = new ArrayList<>();
        for(int i = 1; i <= N; i++){
            visited = new int[N + 1];
            visited[i] = 1;
            cnt = 1;
            dfs(i);
            if(cnt > max){
                list.clear();
                list.add(i);
                max = cnt;
            } else if(cnt == max){
                list.add(i);
            }
        }

        list.sort((o1, o2) ->{
            return o1 - o2;
        });

        for(int num : list){
            System.out.print(num + " ");
        }



    }
}