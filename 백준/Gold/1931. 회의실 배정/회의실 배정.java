import java.util.*;
import java.io.*;

public class Main{

    static class Node{
        int start;
        int end;

        Node(int start, int end){
            this.start = start;
            this.end = end;
        }
    }

    // 빨리 끝나는 거 먼저 뽑기? 빨리 끝나는 거 끝나면 그 시간 이후로 가장 빨리 시작하는 거 고르기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        List<Node> list = new ArrayList<>();

        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            list.add(new Node(start, end));
        }

        list.sort((o1, o2) ->{
            if(o1.end == o2.end){
                return o1.start - o2.start;
            }
            return o1.end - o2.end;
        });

        int l = list.get(0).start;
        int r = list.get(0).end;
        long ret = 1;
        for(int i = 1; i < N; i++){
            if(list.get(i).start >= r){
                r = list.get(i).end;
                ret++;
            }
        }


        System.out.println(ret);
    }
}