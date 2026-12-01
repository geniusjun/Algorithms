import java.util.*;
import java.io.*;

public class 수학숙제2{

    static int N;
    static List<String> list;

    static String removeZero(String input){
        while(input.startsWith("0") && input.length() != 1){
            input = input.substring(1);
        }
        return input;
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        list = new ArrayList<>();

        while(N-- > 0){
            String input = br.readLine();
            boolean isDigit = false;
            int startIdx = -1;
            for(int i = 0; i < input.length(); i++){
                char c = input.charAt(i);
                if (Character.isDigit(c)) {
                    if(!isDigit){
                        isDigit = true;
                        startIdx = i;
                    }
                } else{
                    if(isDigit){
                        String num = removeZero(input.substring(startIdx, i));
                        list.add(num);
                    }
                    isDigit = false;
                }
            }

            if(isDigit){
                String num = removeZero(input.substring(startIdx));
                list.add(num);
            }
        }
        list.sort((o1, o2) ->{
            if(o1.length() != o2.length()){
                return o1.length() - o2.length();
            }
            return o1.compareTo(o2);
        });

        for(int i = 0; i < list.size(); i++){
            System.out.println(list.get(i));
        }
    }
}