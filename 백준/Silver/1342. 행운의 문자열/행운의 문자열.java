import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static String s;
    static StringBuilder sb = new StringBuilder();
    static int count = 0;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        s = br.readLine();
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        s = new String(chars);
        visited = new boolean[s.length()];
        func(0);
        System.out.println(count);
    }

    static void func(int depth){
        if(depth == s.length()){
            count++;
            return;
        }
        char prev = '.';
        for(int i = 0; i < s.length(); i++){
            if(!visited[i] && s.charAt(i) != prev && (sb.length() == 0 || sb.charAt(sb.length()-1) != s.charAt(i))){
                visited[i] = true;
                sb.append(s.charAt(i));
                func(depth+1);
                sb.deleteCharAt(sb.length()-1);
                visited[i] = false;
                prev = s.charAt(i);
            }
        }
    }
}