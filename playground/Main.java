import java.util.*;
import java.io.*;

public class Main{

    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int Y, X, ret;
    static ArrayDeque<Node> fireDeque;
    static char[][] maps;
    static int[][] jVisited, fVisited;
    static Node jihoon;

    static class Node{
        int y;
        int x;

        Node(int y, int x){
            this.y = y;
            this.x = x;
        }
    }

    static void fBfs(){
        while(!fireDeque.isEmpty()){
            Node front = fireDeque.pollFirst();
            for(int i = 0; i < 4; i++){
                int ny = front.y + dy[i];
                int nx = front.x + dx[i];
                if(ny < 0 || nx < 0 || ny >= Y || nx >= X || maps[ny][nx] == '#'){
                    continue;
                }
                if(fVisited[ny][nx] != -1){
                    continue;
                }
                fVisited[ny][nx] = fVisited[front.y][front.x] + 1;
                fireDeque.addLast(new Node(ny, nx));
            }
        }
    }

    static void jBfs(int y, int x){
        jVisited[y][x] = 0;
        ArrayDeque<Node> deque = new ArrayDeque<>();
        deque.addLast(new Node(y, x));
        while(!deque.isEmpty()){
            Node front = deque.pollFirst();
            for(int i = 0; i < 4; i++){
                int ny = front.y + dy[i];
                int nx = front.x + dx[i];
                if(ny < 0 || nx < 0 || ny >= Y || nx >= X || maps[ny][nx] == '#'){
                    continue;
                }
                if(jVisited[ny][nx] != -1){
                    continue;
                }
                jVisited[ny][nx] = jVisited[front.y][front.x] + 1;
                deque.addLast(new Node(ny, nx));
            }
        }
    }

    // 불 bfs, 지훈이 bfs 돌리기
    // 가장자리에 bfs값 최소가 정답, 아무것도 없으면 못가는 것.
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Y = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        maps = new char[Y][X];
        fireDeque = new ArrayDeque<>();
        for(int i = 0; i < Y; i++){
            String input = br.readLine();
            for(int j = 0; j < X; j++){
                char c = input.charAt(j);
                if(c == 'F'){
                    fireDeque.addLast(new Node(i, j));
                }
                if (c == 'J') {
                    jihoon = new Node(i, j);
                }
                maps[i][j] = c;
            }
        }

        jVisited = new int[Y][X];
        fVisited = new int[Y][X];
        for(int i = 0; i < Y; i++){
            Arrays.fill(jVisited[i], -1);
            Arrays.fill(fVisited[i], -1);
        }

        int fireSize = fireDeque.size();
        for(int i = 0; i < fireSize; i++){
            Node here = fireDeque.pollFirst();
            fVisited[here.y][here.x] = 0;
            fireDeque.addLast(here);
        }

        fBfs();
        jBfs(jihoon.y, jihoon.x);

        ret = Integer.MAX_VALUE;

        for(int i = 0; i < Y; i++){
            if(jVisited[i][0] == -1){
                continue;
            }
            if(fVisited[i][0] == -1 || jVisited[i][0] < fVisited[i][0]){
                ret = Math.min(ret, jVisited[i][0]);
            }
        }

        for(int i = 0; i < Y; i++){
            if(jVisited[i][X - 1] == -1){
                continue;
            }
            if(fVisited[i][X - 1] == -1 || jVisited[i][X - 1] < fVisited[i][X - 1]){
                ret = Math.min(ret, jVisited[i][X - 1]);
            }
        }

        for(int i = 0; i < X; i++){
            if(jVisited[0][i] == -1){
                continue;
            }
            if(fVisited[0][i] == -1 || jVisited[0][i] < fVisited[0][i]){
                ret = Math.min(ret, jVisited[0][i]);
            }
        }

        for(int i = 0; i < X; i++){
            if(jVisited[Y - 1][i] == -1){
                continue;
            }
            if(fVisited[Y - 1][i] == -1 || jVisited[Y - 1][i] < fVisited[Y - 1][i]){
                ret = Math.min(ret, jVisited[Y - 1][i]);
            }
        }

        if(ret == Integer.MAX_VALUE){
            System.out.println("IMPOSSIBLE");
        } else{
            System.out.println(ret + 1);
        }


    }
}