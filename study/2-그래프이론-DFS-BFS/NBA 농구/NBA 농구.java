import java.util.*;
import java.io.*;

public class NBA 농구{

    static int N, oneScore, twoScore, oneWinTime, twoWinTime;
    static int WinTeam = 0; // 0: 동점, 1: 1팀 리드, 2: 2팀 리드

    static int timeToSec(int min, int sec){
        return min * 60 + sec;
    }

    static String secToTime(int num){
        String min = String.valueOf(num / 60);
        if(min.length() == 1){
            min = "0" + min;
        }
        String time = String.valueOf(num % 60);
        if(time.length() == 1){
            time = "0" + time;
        }
        return min + ":" + time;
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        int startWinTime = 0;

        while(N-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int team = Integer.parseInt(st.nextToken());
            if(team == 1){
                oneScore++;
            } else {
                twoScore++;
            }

            String[] time = st.nextToken().split(":");
            int min = Integer.parseInt(time[0]);
            int sec = Integer.parseInt(time[1]);

            if(oneScore > twoScore){
                if(WinTeam != 1){
                    WinTeam = 1;
                    startWinTime = timeToSec(min, sec);
                }
            } else if(oneScore < twoScore){
                if(WinTeam != 2){
                    WinTeam = 2;
                    startWinTime = timeToSec(min, sec);
                }
            } else{
                if (WinTeam == 1) {
                    oneWinTime += timeToSec(min, sec) - startWinTime;
                } else if (WinTeam == 2) {
                    twoWinTime += timeToSec(min, sec) - startWinTime;
                }
                WinTeam = 0;
            }
        }

        if (oneScore != twoScore) {
            if(WinTeam == 1){
                oneWinTime += timeToSec(48, 0) - startWinTime;
            } else if(WinTeam == 2){
                twoWinTime += timeToSec(48, 0) - startWinTime;
            }
        }

        System.out.println(secToTime(oneWinTime));
        System.out.println(secToTime(twoWinTime));

    }
}