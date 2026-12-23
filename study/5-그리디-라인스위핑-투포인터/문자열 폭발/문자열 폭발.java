import java.util.*;
import java.io.*;

public class 문자열 폭발{

    static String input, bomb;
    static ArrayDeque<Character> stack;


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        input = br.readLine();
        bomb = br.readLine();
        stack = new ArrayDeque<>();
        for(int i = 0; i < input.length(); i++){
            stack.addLast(input.charAt(i));
            if(stack.size() >= bomb.length() && stack.peekLast() == bomb.charAt(bomb.length() - 1)){
                StringBuilder sb = new StringBuilder();
                for(int j = 0; j < bomb.length(); j++){
                    sb.append(stack.pollLast());
                }
                sb.reverse();
                if(!bomb.equals(sb.toString())){
                    String s = sb.toString();
                    for(int k = 0; k < sb.length(); k++){
                        stack.addLast(s.charAt(k));
                    }
                }
            }
        }

        if(stack.isEmpty()){
            System.out.println("FRULA");
        } else{
            StringBuilder sb = new StringBuilder();
            while(!stack.isEmpty()){
                sb.append(stack.pollFirst());
            }
            System.out.println(sb);
        }



    }
}