import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int tc = 0; tc < t; tc++){
            String s = br.readLine();
            int count = 0;
            while(!s.equals("6174")){
                char[] ch = s.toCharArray();
                Arrays.sort(ch);
                StringBuilder a = new StringBuilder();
                StringBuilder b = new StringBuilder();
                for(int i = 0; i < ch.length; i++){
                    a.insert(0, ch[i]);
                    b.append(ch[i]);
                }
                s = String.format("%04d", Integer.parseInt(a.toString()) - Integer.parseInt(b.toString()));
                count++;
            }
            sb.append(count).append("\n");
        }
        System.out.println(sb);
    }
}
