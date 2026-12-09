import java.util.*;
import java.io.*;

public class Main{

    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int Y, X, ret;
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

    static void bfs(int y, int x){
        visited[y][x] = 1;
        ArrayDeque<Node> deque = new ArrayDeque<>();
        deque.addLast(new Node(y, x));
        while(!deque.isEmpty()){
            Node front = deque.pollFirst();
            for(int i = 0; i < 4; i++){
                int ny = front.y + dy[i];
                int nx = front.x + dx[i];
                if(ny < 0 || nx < 0 || ny >= Y || nx >= X || visited[ny][nx] != 0){
                    continue;
                }
                if(maps[ny][nx] == 'L'){
                    visited[ny][nx] = visited[front.y][front.x] + 1;
                    ret = Math.max(ret, visited[ny][nx]);
                    deque.addLast(new Node(ny, nx));
                }
            }
        }

    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Y = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        maps = new char[Y][X];
        ret = Integer.MIN_VALUE;

        for(int i = 0; i < Y; i++){
            String input = br.readLine();
            for(int j = 0; j < X; j++){
                maps[i][j] = input.charAt(j);
            }
        }

        for(int i = 0; i < Y; i++){
            for(int j = 0; j < X; j++){
                if(maps[i][j] == 'L'){
                    visited = new int[Y][X];
                    bfs(i, j);
                }
            }
        }

        System.out.println(ret - 1);

    }
}