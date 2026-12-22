import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int tc = 0; tc < t; tc++){
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            String[] arr = new String[n];
            for(int i = 0; i < n; i++){
                arr[i] = st.nextToken();
            }
            st = new StringTokenizer(br.readLine());
            String[] arr2 = new String[n];
            for(int i = 0; i < n; i++){
                arr2[i] = st.nextToken();
            }
            int[] change = new int[n];
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    if(arr[i].equals(arr2[j])){
                        change[i] = j;
                    }
                }
            }
            st = new StringTokenizer(br.readLine());
            String[] arr3 = new String[n];
            for(int i = 0; i < n; i++){
                arr3[i] = st.nextToken();
            }
            for(int i = 0; i < n; i++){
                sb.append(arr3[change[i]] + " ");
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}