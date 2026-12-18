import java.util.*;
import java.io.*;

public class 괄호 추가하기{

    static int N;
    static long ret;
    static List<Integer> numList;
    static List<Character> opList;

    static long cal(long num1, long num2, char op){
        if(op == '+'){
            return num1 + num2;
        } else if(op == '-'){
            return num1 - num2;
        }
        return num1 * num2;
    }

    static void go(int idx, long sum){
        if(idx == opList.size()){
            ret = Math.max(ret, sum);
            return;
        }
        // 괄호 안침
        long nextSum = cal(sum, numList.get(idx + 1), opList.get(idx));
        go(idx + 1, nextSum);

        // 괄호 쳐서 앞에 꺼 미리 더해오기, 단 현재 연산자가 하나 더 남아있을 때
        if(idx < opList.size() - 1){
            long nextnextSum = cal(numList.get(idx + 1), numList.get(idx + 2), opList.get(idx + 1));
            go(idx + 2, cal(sum, nextnextSum, opList.get(idx)));
        }
    }


    // 괄호를 치고 시작했으면, 다음 거는 치면 안됨.
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        String input = br.readLine();

        numList = new ArrayList<>();
        opList = new ArrayList<>();

        for(int i = 0; i < N; i++){
            if(i % 2 == 0){
                numList.add(Integer.parseInt(String.valueOf(input.charAt(i))));
            } else{
                opList.add(input.charAt(i));
            }
        }



        ret = Integer.MIN_VALUE;
        go(0, numList.get(0));

        System.out.println(ret);

    }
}