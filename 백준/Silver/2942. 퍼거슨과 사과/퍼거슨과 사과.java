import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        int r = Integer.parseInt(st.nextToken());
        int g = Integer.parseInt(st.nextToken());
        for(int i = 1; i <= Math.min(r,g); i++){
            if(r % i == 0 && g % i == 0){
                sb.append(i).append(" ").append(r/i).append(" ").append(g/i).append("\n");
            }
        }
        System.out.println(sb);
    }
}