import java.util.*;
import java.io.*;

public class Main{

    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int Y, X, prevCheese, ret;
    static List<Node> meltingList;
    static int[][] pans, visited;

    static void findCheese(int y, int x){
        visited[y][x] = 1;
        for(int i = 0; i < 4; i++){
            int ny = y + dy[i];
            int nx = x + dx[i];
            if(ny < 0 || nx < 0 || ny >= Y || nx >= X || visited[ny][nx] != 0){
                continue;
            }
            if(pans[ny][nx] == 1){
                visited[ny][nx] = 1;
                meltingList.add(new Node(ny, nx));
            }
            if(pans[ny][nx] == 0) {
                findCheese(ny, nx);
            }
        }
    }
    static void melt(){
        for(int i = 0; i < meltingList.size(); i++){
            pans[meltingList.get(i).y][meltingList.get(i).x] = 0;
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

    // 녹일 치즈 찾기 (좌표 담기)
    // 녹이기
    // 없으면 녹일 치즈 갯수 출력
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Y = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        pans = new int[Y][X];
        for(int i = 0; i < Y; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < X; j++){
                pans[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        prevCheese = 0;
        ret = 0;

        while(true){
            visited = new int[Y][X];
            meltingList = new ArrayList<>();
            findCheese(0,0);

            if(meltingList.isEmpty()){
                break;
            }
            ret++;
            prevCheese = meltingList.size();
            melt();
        }

        System.out.println(ret);
        System.out.println(prevCheese);


    }
}