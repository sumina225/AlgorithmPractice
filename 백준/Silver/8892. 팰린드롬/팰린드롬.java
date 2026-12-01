import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder ans = new StringBuilder();
        cute : for(int tc = 1; tc <= t; tc++){
            int k = Integer.parseInt(br.readLine());
            String[] s = new String[k];
            for(int i = 0; i < k; i++){
                s[i] = br.readLine();
            }
            for(int i = 0; i < k; i++){
                for(int j = 0;j < k; j++){
                    if(i == j) continue;
                    StringBuilder sb = new StringBuilder();
                    sb.append(s[i]).append(s[j]);
                    if(sb.toString().equals(sb.reverse().toString())){
                        ans.append(sb.toString() + "\n");
                        continue cute;
                    }
                }
            }
            ans.append(0).append("\n");
        }
        System.out.println(ans);
    }
}
