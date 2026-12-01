import java.util.*;
import java.io.*;

public class 빈도 정렬2{

    static int N, C;
    static Map<Integer, Integer> map;
    static Set<Integer> set;
    static List<Node> list;

    static class Node{
        int idx;
        int order;

        Node(int idx, int order){
            this.idx = idx;
            this.order = order;
        }
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        map = new HashMap<>();
        set = new HashSet<>();
        list = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            int num = Integer.parseInt(st.nextToken());
            if(!set.contains(num)){
                set.add(num);
                map.put(num, map.getOrDefault(num, 0) + 1);
                list.add(new Node(num, i));
            } else{
                map.put(num, map.getOrDefault(num, 0) + 1);
            }
        }

        list.sort((o1, o2) ->{
            if(map.get(o1.idx).equals(map.get(o2.idx))){
                return o1.order - o2.order;
            }
            return map.get(o2.idx) - map.get(o1.idx);
        });

        for(int i = 0; i < list.size(); i++){
            int cnt = map.get(list.get(i).idx);
            for(int j = 0; j < cnt; j++){
                System.out.print(list.get(i).idx + " ");
            }
        }

    }
}