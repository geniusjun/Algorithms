import java.util.*;
import java.io.*;

public class 연구소2{

    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int[][] maps, visited, wMaps;
    static int ret, Y, X;

    static void makeWall(int start, int cnt){
        if(cnt == 3){
            wMaps = copyMaps();
            visited = new int[Y][X];
            for(int i = 0; i < Y; i++){
                for(int j = 0; j < X; j++){
                    if(wMaps[i][j] == 2 && visited[i][j] == 0){
                        virus(i, j);
                    }
                }
            }

            ret = Math.max(ret, countSafe());
            return;
        }

        for(int i = start; i < Y * X; i++){
            int y = i / X;
            int x = i % X;

            if(maps[y][x] == 0){
                maps[y][x] = 1;
                makeWall(i + 1, cnt + 1);
                maps[y][x] = 0;
            }
        }
    }

    static int[][] copyMaps(){
        int[][] nMaps = new int[Y][X];
        for(int i = 0; i < Y; i++){
            for(int j = 0; j < X; j++){
                nMaps[i][j] = maps[i][j];
            }
        }
        return nMaps;
    }

    static void virus(int y, int x){
        visited[y][x] = 1;
        wMaps[y][x] = 2;
        for(int i = 0; i < 4; i++){
            int ny = y + dy[i];
            int nx = x + dx[i];
            if(ny >= Y || nx >= X || ny < 0 || nx < 0 || wMaps[ny][nx] == 1){
                continue;
            }

            if(wMaps[ny][nx] == 0 && visited[ny][nx] == 0){
                virus(ny, nx);
            }
        }
    }

    static int countSafe(){
        int safeArea = 0;
        for(int i = 0; i < Y; i++){
            for(int j = 0; j < X; j++){
                if(wMaps[i][j] == 0){
                    safeArea++;
                }
            }
        }
        return safeArea;
    }


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 벽 세개 세우고
        // 바이러스 전파
        // 안전영역 갯수 세고
        // 초기화

        StringTokenizer st = new StringTokenizer(br.readLine());
        Y = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        maps = new int[Y][X];

        for(int i = 0; i < Y; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < X; j++){
                maps[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        ret = Integer.MIN_VALUE;
        makeWall(0, 0);

        System.out.println(ret);



    }
}