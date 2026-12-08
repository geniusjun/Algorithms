import java.util.*;
import java.io.*;

public class Main{

    static int N;
    static int[] ret, nums;
    static ArrayDeque<Integer> stack;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        ret = new int[N];

        for(int i = 0; i < N; i++){
            ret[i] = -1;
        }

        nums = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            nums[i] = Integer.parseInt(st.nextToken());
        }

        stack = new ArrayDeque<>();
        for(int i = 0; i < N; i++){
            if(!stack.isEmpty() && nums[i] > nums[stack.peekLast()]){
                while(!stack.isEmpty() && nums[i] > nums[stack.peekLast()]){
                    ret[stack.peekLast()] = nums[i];
                    stack.pollLast();
                }
                stack.addLast(i);
            } else {
                stack.addLast(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < N; i++){
            sb.append(ret[i]).append(' ');
        }
        System.out.println(sb);

    }
}