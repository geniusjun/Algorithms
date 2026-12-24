import java.util.*;
import java.io.*;

public class Main{

    static int N, ret;

    static class Problem{
        int deadLine;
        int ramen;

        Problem(int deadLine, int ramen){
            this.deadLine = deadLine;
            this.ramen = ramen;
        }
    }

    // 최소를 줄이는 식으로 -> Qsize > deadline 이면 최소 빼기 -> 최소힙
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        List<Problem> list = new ArrayList<>();

        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int deadLine = Integer.parseInt(st.nextToken());
            int ramen = Integer.parseInt(st.nextToken());
            list.add(new Problem(deadLine, ramen));
        }

        list.sort((o1, o2) -> {
           return o1.deadLine - o2.deadLine;
        });

        PriorityQueue<Problem> pq = new PriorityQueue<>((o1, o2) ->{
            return o1.ramen - o2.ramen;
        });


        for(int i = 0; i < N; i++){
            pq.add(list.get(i));
            if(pq.size() > list.get(i).deadLine){
                pq.poll();
            }
        }

        ret = 0;
        while(!pq.isEmpty()){
            ret += pq.poll().ramen;
        }

        System.out.println(ret);
    }
}