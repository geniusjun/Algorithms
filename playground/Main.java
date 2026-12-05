import java.util.*;
import java.io.*;

public class Main{

    static int N, erase, root, ret;
    static List<Integer>[] adjList;

    static void dfs(int here){
        int child = 0;
        for(int there : adjList[here]){
            if(there == erase){
                continue;
            }
            child++;
            dfs(there);
        }

        if(child == 0){
            ret++;
        }
    }


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        adjList = new ArrayList[N];

        for(int i = 0; i < N; i++) {
            adjList[i] = new ArrayList<>();
        }
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            int parent = Integer.parseInt(st.nextToken());
            if(parent == -1){
                root = i;
            } else{
                adjList[parent].add(i);
            }
        }

        erase = Integer.parseInt(br.readLine());

        if(erase == root){
            System.out.println(0);
        } else{
            ret = 0;
            dfs(root);
            System.out.println(ret);
        }

    }
}