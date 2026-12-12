import java.util.*;
import java.io.*;

public class 인구 이동{

    // dfs로 국경 열린곳 모으기
    // 평탄화 해주기
    // 또 dfs 반복

    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int N, L, R, ret;
    static int[][] maps, visited;
    static List<Node> countryList;

    static class Node{
        int y;
        int x;

        Node(int y, int x){
            this.y = y;
            this.x = x;
        }
    }

    static void dfs(int y, int x){
        visited[y][x] = 1;
        for(int i = 0; i < 4; i++){
            int ny = y + dy[i];
            int nx = x + dx[i];
            if(ny < 0 || nx < 0 || ny >= N || nx >= N || visited[ny][nx] != 0){
                continue;
            }
            int gap = Math.abs(maps[y][x] - maps[ny][nx]);
            if(gap >= L && gap <= R){
                countryList.add(new Node(ny, nx));
                dfs(ny, nx);
            }
        }
    }

    static void move(){
        int sum = 0;
        for(int i = 0; i < countryList.size(); i++){
            sum += maps[countryList.get(i).y][countryList.get(i).x];
        }
        int average = sum / countryList.size();
        for(int i = 0; i < countryList.size(); i++){
            maps[countryList.get(i).y][countryList.get(i).x] = average;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());

        maps = new int[N][N];

        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++){
                maps[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        ret = 0;

        while(true){
            visited = new int[N][N];
            countryList = new ArrayList<>();
            boolean isMove = false;
            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    if(visited[i][j] == 0){
                        countryList.add(new Node(i, j));
                        dfs(i, j);
                    }
                    if(countryList.size() >= 2){
                        isMove = true;
                        move();
                    }
                    countryList.clear();
                }
            }
            if(isMove){
                ret++;
            } else{
                break;
            }
        }

        System.out.println(ret);
    }
}