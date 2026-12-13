import java.util.*;
import java.io.*;

public class 뮤탈리스크{

    static int N, A, B, C;
    static int[][][] visited;

    static class Node{
        int a;
        int b;
        int c;

        Node(int a, int b, int c){
            this.a = a;
            this.b = b;
            this.c = c;
        }
    }

    static int[][] damage = {
            {9, 3, 1},
            {9, 1, 3},
            {3, 9, 1},
            {3, 1, 9},
            {1, 9, 3},
            {1, 3, 9}
    };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        A = 0;
        B = 0;
        C = 0;
        StringTokenizer st = new StringTokenizer(br.readLine());
        if(N == 3){
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            C = Integer.parseInt(st.nextToken());
        } else if(N == 2){
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
        } else if (N == 1){
            A = Integer.parseInt(st.nextToken());
        }

        visited = new int[61][61][61];
        ArrayDeque<Node> deque = new ArrayDeque<>();
        deque.addLast(new Node(A, B, C));
        visited[A][B][C] = 1;
        while(!deque.isEmpty()){
            Node front = deque.pollFirst();
            for(int i = 0; i < 6; i++){
                int damagedA = Math.max(0, front.a - damage[i][0]);
                int damagedB = Math.max(0, front.b - damage[i][1]);
                int damagedC = Math.max(0, front.c - damage[i][2]);

                if(damagedA == 0 && damagedB == 0 && damagedC == 0){
                    visited[0][0][0] = visited[front.a][front.b][front.c];
                    deque.clear();
                    break;
                }
                if(visited[damagedA][damagedB][damagedC] == 0){
                    visited[damagedA][damagedB][damagedC] = visited[front.a][front.b][front.c] + 1;
                    deque.addLast(new Node(damagedA, damagedB, damagedC));
                }
            }
        }


        System.out.println(visited[0][0][0]);



    }
}