import java.util.*;
import java.io.*;

public class Main{

    static int Y, X, x1, y1, x2, y2, ret;
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static boolean isMeet;
    static char[][] maps;
    static int[][] visited;

    static class Node{
        int y;
        int x;

        Node(int y, int x){
            this.y = y;
            this.x = x;
        }
    }


    // 좌표값 -1 해서 받기
    // 상하좌우로 가면서 1인것들 담기 (만약 초코바 있으면 그 시간이 정답)
    // 반복

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Y = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        maps = new char[Y][X];
        visited = new int[Y][X];

        st = new StringTokenizer(br.readLine());
        y1 = Integer.parseInt(st.nextToken()) - 1;
        x1 = Integer.parseInt(st.nextToken()) - 1;
        y2 = Integer.parseInt(st.nextToken()) - 1;
        x2 = Integer.parseInt(st.nextToken()) - 1;

        for(int i = 0; i < Y; i++){
            String input = br.readLine();
            for(int j = 0; j < X; j++){
                maps[i][j] = input.charAt(j);
            }
        }

        isMeet = false;
        ret = 0;
        ArrayDeque<Node> deque = new ArrayDeque<>();
        ArrayDeque<Node> tempQ = new ArrayDeque<>();
        visited[y1][x1] = 1;
        deque.addLast(new Node(y1, x1));
        while(!deque.isEmpty()){
            ret++;
            while (!deque.isEmpty()) {
                Node front = deque.pollFirst();
                for(int i = 0; i < 4; i++){
                    int ny = front.y + dy[i];
                    int nx = front.x + dx[i];
                    if(ny < 0 || nx < 0 || ny >= Y || nx >= X || visited[ny][nx] != 0){
                        continue;
                    }

                    if(maps[ny][nx] == '#'){
                        System.out.println(ret);
                        return;
                    }

                    visited[ny][nx] = 1;
                    if(maps[ny][nx] == '1'){
                        tempQ.addLast(new Node(ny, nx));
                    } else if(maps[ny][nx] == '0'){
                       deque.addLast(new Node(ny, nx));
                    }
                }
            }
            deque = tempQ;
            tempQ = new ArrayDeque<>();
        }
    }
}