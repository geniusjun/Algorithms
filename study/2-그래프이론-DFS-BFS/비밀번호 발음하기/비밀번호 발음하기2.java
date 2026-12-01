import java.util.*;
import java.io.*;

public class 비밀번호 발음하기2{

    static boolean isGood;

    static boolean isMo(String input){
        for(int i = 0; i < input.length(); i++){
            char c = input.charAt(i);
            if(Mo(c)){
                return true;
            }
        }
        return false;
    }

    static boolean isThree(String input){
        int moCnt = 0;
        int jaCnt = 0;
        for(int i = 0; i < input.length(); i++){
            char c = input.charAt(i);
            if(Mo(c)){
                moCnt++;
                jaCnt = 0;
            } else {
                jaCnt++;
                moCnt = 0;
            }
            if(jaCnt >= 3 || moCnt >= 3){
                return false;
            }
        }
        return true;
    }

    static boolean isSame(String input){
        for(int i = 0; i < input.length() - 1; i++){
            if(input.charAt(i) == input.charAt(i + 1)){
                if(input.charAt(i) == 'e'){
                    continue;
                } else if(input.charAt(i) == 'o'){
                    continue;
                } else{
                    return false;
                }
            }
        }
        return true;
    }

    static boolean Mo(Character c){
        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
            return true;
        }
        return false;
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            isGood = true;
            String input = br.readLine();
            if(input.equals("end")){
                break;
            }

            if(!isMo(input)){
                isGood = false;
            }

            if(!isThree(input)){
                isGood = false;
            }


            if(!isSame(input)){
                isGood = false;
            }

            if(isGood){
                System.out.println("<" + input + ">" + " is acceptable.");
            } else{
                System.out.println("<" + input + ">" + " is not acceptable.");
            }

        }

    }
}