import java.util.*;
import java.io.*;

public class Main{

    static class Jewel{
        int M;
        int V;

        Jewel(int M, int V){
            this.M = M;
            this.V = V;
        }
    }


    // 가져갈 수 있는 것들 중에서 가장 가격이 비싼것 가져가기 -> 최대힙에서 하나만 가져가기?
    // 가져갈 수 있는 무게면 힙에 넣기
    // 다음 거 못가져가는 무게면 최대힙에 있는거 하나 빼가기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        List<Jewel> jewelList = new ArrayList<>();
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());
            int V = Integer.parseInt(st.nextToken());
            jewelList.add(new Jewel(M, V));
        }

        jewelList.sort((o1, o2) -> {
           return o1.M - o2.M;
        });

        long ret = 0;

        List<Integer> bagList = new ArrayList<>();

        for(int i = 0; i < K; i++){
            bagList.add(Integer.parseInt(br.readLine()));
        }

        bagList.sort((o1,o2)->{
            return o1 - o2;
        });

        PriorityQueue<Jewel> pq = new PriorityQueue<>((o1, o2) -> {
            return o2.V - o1.V;
        });
        int idx = 0;
        for(int i = 0; i < bagList.size(); i++){
            while(idx < jewelList.size() && jewelList.get(idx).M <= bagList.get(i)){
                pq.add(jewelList.get(idx));
                idx++;
            }
            if(!pq.isEmpty()) {
                ret += pq.poll().V;
            }
        }

        System.out.println(ret);
    }
}