import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();
        int blue = 0;
        int red = 0;
        char prev = 'W';
        for(int i = 0; i < n; i++){
            if(s.charAt(i) == prev){
                continue;
            }
            if(s.charAt(i) == 'B'){
                blue++;
                prev = 'B';
            } else{
                red++;
                prev = 'R';
            }
        }
        int ans = 1 + Math.min(blue, red);
        System.out.println(ans);
    }
}