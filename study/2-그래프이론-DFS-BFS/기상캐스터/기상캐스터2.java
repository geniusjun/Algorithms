import java.util.*;
import java.io.*;

public class 기상캐스터2{

    static int Y, X;
    static char[][] arr;
    static int[][] visited;

    static void go(int y, int x){
        int nx = x + 1;
        if(nx < X && arr[y][nx] == '.'){
            visited[y][nx] = visited[y][x] + 1;
            go(y, nx);
        }
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Y = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        arr = new char[Y][X];
        visited = new int[Y][X];

        for(int i = 0; i < Y; i++){
            String input = br.readLine();
            for(int j = 0; j < X; j++){
                arr[i][j] = input.charAt(j);
                visited[i][j] = -1;
            }
        }

        for(int i = 0; i < Y; i++){
            for(int j = 0; j < X; j++){
                if(arr[i][j] == 'c'){
                    visited[i][j] = 0;
                    go(i, j);
                }
            }
        }

        for(int i = 0; i < Y; i++){
            for(int j = 0; j < X; j++){
                System.out.print(visited[i][j] + " ");
            }
            System.out.println();
        }

    }
}