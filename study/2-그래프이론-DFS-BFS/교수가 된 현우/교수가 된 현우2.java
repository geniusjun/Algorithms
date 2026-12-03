import java.util.*;
import java.io.*;

public class 교수가 된 현우2{

    static int T, fiveCnt;


    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());
        while(T-- > 0){
            int num = Integer.parseInt(br.readLine());
            fiveCnt = 0;

            for(long i = 5; i <= num; i*=5){
                fiveCnt += num / i;
            }

            System.out.println(fiveCnt);

        }
    }
}