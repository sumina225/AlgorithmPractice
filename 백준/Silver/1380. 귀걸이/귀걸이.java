
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int n = 0;
        int tc = 1;
        while((n = Integer.parseInt(br.readLine())) != 0) {
            String[] names = new String[n];
            for(int i = 0; i < n; i++) {
                names[i] = br.readLine();
            }
            int[] nums = new int[n];
            for(int i = 0; i < 2*n-1; i++){
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                char c = st.nextToken().charAt(0);
                nums[a-1]++;
            }
            for(int i = 0; i < n; i++) {
                if(nums[i] != 2){
                    sb.append(tc++).append(" ").append(names[i]).append("\n");
                    break;
                }
            }
        }
        System.out.println(sb);
    }
}
