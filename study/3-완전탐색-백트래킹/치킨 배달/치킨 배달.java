import java.util.*;
import java.io.*;

public class 치킨 배달{

    static int N, M, ret;
    static int[][] maps, visited;
    static List<Node> houseList, chickenList;

    static int calStreet(Node house, Node chicken){
        return Math.abs(house.y - chicken.y) + Math.abs(house.x - chicken.x);
    }

    static int findStreets(List<Node> curList){
        int streets = 0;
        for(int i = 0; i < houseList.size(); i++){
            int minStreet = Integer.MAX_VALUE;
            for(int j = 0; j < curList.size(); j++){
                minStreet = Math.min(minStreet, calStreet(houseList.get(i), curList.get(j)));
            }
            streets += minStreet;
        }
        return streets;
    }

    static void dfs(int start, List<Node> curList){
        if(curList.size() == M){
            ret = Math.min(ret, findStreets(curList));
            return;
        }

        for(int i = start; i < chickenList.size(); i++){
            curList.add(chickenList.get(i));
            dfs(i + 1, curList);
            curList.remove(chickenList.get(i));
        }

    }

    static class Node{
        int y;
        int x;

        Node(int y, int x){
            this.y = y;
            this.x = x;
        }
    }

    // 치킨 거리 = 집과 가장 가까운 치킨집 사이의 거리
    // 치킨집마다 개수만큼 구해서 최소구하기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        maps = new int[N][N];
        visited = new int[N][N];
        houseList = new ArrayList<>();
        chickenList = new ArrayList<>();

        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++){
                int num = Integer.parseInt(st.nextToken());
                if(num == 2){
                    chickenList.add(new Node(i, j));
                } else if(num == 1){
                    houseList.add(new Node(i, j));
                }
                maps[i][j] = num;
            }
        }
        ret = Integer.MAX_VALUE;
        List<Node> curList = new ArrayList<>();
        dfs(0, curList);


        System.out.println(ret);
    }
}