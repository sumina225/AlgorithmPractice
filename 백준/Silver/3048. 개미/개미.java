import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static class Ant {
        char x;
        boolean d;

        Ant(char x, boolean d) {
            this.x = x;
            this.d = d;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n1 = Integer.parseInt(st.nextToken());
        int n2 = Integer.parseInt(st.nextToken());
        String s1 = br.readLine();
        String s2 = br.readLine();
        Ant[] ants = new Ant[n1 + n2];
        for(int i = 0; i < n1; i++){
            ants[n1-i-1] = new Ant(s1.charAt(i), true);    // 1이 오른쪽가는애들
        }
        for(int i = n1; i < n1 + n2; i++){
            ants[i] = new Ant(s2.charAt(i - n1), false);
        }
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            for(int i = 0; i < ants.length - 1; i++){
                if(ants[i].d && ants[i].d != ants[i+1].d){
                    char temp = ants[i].x;
                    ants[i].x = ants[i+1].x;
                    ants[i+1].x = temp;
                    ants[i].d = !ants[i].d;
                    ants[i+1].d = !ants[i+1].d;
                    i++;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(Ant ant : ants){
            sb.append(ant.x);
        }
        System.out.println(sb);

    }
}
