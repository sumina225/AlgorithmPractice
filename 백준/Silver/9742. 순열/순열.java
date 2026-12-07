import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static String a;
    static int b;
    static int count;
    static StringBuilder ans = new StringBuilder();
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s;
        StringTokenizer st;
        while((s = br.readLine()) != null){
            st = new StringTokenizer(s);
            a = st.nextToken();
            b = Integer.parseInt(st.nextToken());
            count = 0;
            visited = new boolean[a.length()];
            func(0, new StringBuilder());
            if(count < b){
                ans.append(a).append(" ").append(b).append(" = No permutation").append("\n");
            }
        }
        System.out.println(ans);
    }
    static void func(int depth, StringBuilder sb){
        if(count > b) return;
        if(depth == a.length()){
            count++;
            if(count == b){
                ans.append(a).append(" ").append(b).append(" = ").append(sb).append("\n");
                return;
            }
        }
        for(int i = 0; i < a.length(); i++){
            if(!visited[i]){
                visited[i] = true;
                sb.append(a.charAt(i));
                func(depth+1, sb);
                sb.deleteCharAt(sb.length()-1);
                visited[i] = false;
            }
        }

    }
}