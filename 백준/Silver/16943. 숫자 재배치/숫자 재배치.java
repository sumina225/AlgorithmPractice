import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static String a;
    static String b;
    static char[] astr;
    static char[] bstr;
    static int max;
    static char[] selected;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        a = st.nextToken();
        b = st.nextToken();
        astr = a.toCharArray();
        bstr = b.toCharArray();
        max = -1;
        selected = new char[astr.length];
        visited = new boolean[astr.length];
        Arrays.sort(astr);
        if(a.length() > b.length()){
            System.out.println(max);
            return;
        }
        func(0);
        System.out.println(max);
    }

    static void func(int depth){
        if(depth == astr.length){
            int num = Integer.parseInt(new String(selected));
            if(num < Integer.parseInt(b) && num > max){
                max = num;
            }
            return;
        }
        char prev = '.';
        for(int i = 0; i < astr.length; i++){
            if(depth == 0 && astr[i] == '0') continue;
            if(!visited[i] && prev != astr[i]){
                prev = astr[i];
                visited[i] = true;
                selected[depth] = astr[i];
                func(depth + 1);
                visited[i] = false;
            }
        }
    }
}