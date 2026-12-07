import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int n;
    static String s;
    static int min = 1000000;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        s = br.readLine();
        n = Integer.parseInt(s);
        visited = new boolean[s.length()];
        func(0,"");
        min = min == 1000000 ? 0 : min;
        System.out.println(min);
    }

    static void func(int depth, String s1){
        if(depth == s.length()){
            if(Integer.parseInt(s1) > n) {
                min = Math.min(Integer.parseInt(s1), min);
            }
            return;
        }
        for(int i = 0; i < s.length(); i++){
            if(visited[i]) continue;
            visited[i] = true;
            func(depth+1, s1 + s.charAt(i));
            visited[i] = false;
        }
    }
}