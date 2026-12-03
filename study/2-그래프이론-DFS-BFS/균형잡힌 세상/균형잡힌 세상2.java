import java.util.*;
import java.io.*;

public class 균형잡힌 세상2{

    static ArrayDeque<Character> deque;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            String input = br.readLine();
            if(input.equals(".")) {
                break;
            }
            deque = new ArrayDeque<>();
            for(int i = 0; i < input.length(); i++){
                char c = input.charAt(i);
                if(c == '[' || c == '(') {
                    deque.addLast(c);
                } else if(c == ']'){
                    if(!deque.isEmpty() && deque.peekLast() == '['){
                        deque.pollLast();
                    } else{
                        deque.addLast(c);
                        break;
                    }
                } else if(c == ')'){
                    if(!deque.isEmpty() && deque.peekLast() == '('){
                        deque.pollLast();
                    } else{
                        deque.addLast(c);
                        break;
                    }
                }
            }
            if (!deque.isEmpty()) {
                System.out.println("no");
            } else{
                System.out.println("yes");
            }


        }

    }
}