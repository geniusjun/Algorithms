import java.util.*;
import java.io.*;

public class Main{

    static int N, ret;

    static class Node{
        int pay;
        int day;

        Node(int pay, int day){
            this.pay = pay;
            this.day = day;
        }
    }


    // n일에 해당하는 것들 PQ에 넣고 거기서 제일 돈 많이 주는 거 뽑기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        List<Node> list = new ArrayList<>();


        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int pay = Integer.parseInt(st.nextToken());
            int day = Integer.parseInt(st.nextToken());
            list.add(new Node(pay, day));
        }

        list.sort((o1, o2) -> {
            return o1.day - o2.day;
        });

        PriorityQueue<Node> pq = new PriorityQueue<>((o1,o2)->{
            return o1.pay - o2.pay;
        });

        for(int i = 0; i < N; i++){
            pq.add(list.get(i));
            if(pq.size() > list.get(i).day){
                pq.poll();
            }
        }
        ret = 0;
        while(!pq.isEmpty()){
            ret += pq.poll().pay;
        }

        System.out.print(ret);



    }
}