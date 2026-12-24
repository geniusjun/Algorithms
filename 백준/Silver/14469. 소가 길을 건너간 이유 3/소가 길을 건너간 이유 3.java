import java.util.*;
import java.io.*;

public class Main{

    static class Cow{
        int start;
        int time;

        Cow(int start, int time){
            this.start = start;
            this.time = time;
        }
    }

    // 두 소가 동시에 검문 X
    // 예를 들어, 한 소가 5초에 도착했고 7초 동안 검문을 받으면, 8초에 도착한 그 다음 소는 12초까지 줄을 서야 검문을 받을 수 있음
    // 모든 소가 농장에 들어갈 최소 시간
    // 검문 시간 : 소가 농장에 들어가기 까지 걸리는 시간
    // 라인스위핑
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        List<Cow> list = new ArrayList<>();

        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int time = Integer.parseInt(st.nextToken());
            list.add(new Cow(start, time));
        }

        list.sort((o1, o2) ->{
            return o1.start - o2.start;
        });

        int l = list.get(0).start;
        int r = l + list.get(0).time;
        for(int i = 1; i < N; i++){
            if(list.get(i).start <= r){
                l = r;
                r = l + list.get(i).time;
            } else{ // l > r
                l = list.get(i).start;
                r = l + list.get(i).time;
            }
        }

        System.out.print(r);

    }
}