import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {
            int n = Integer.parseInt(br.readLine());

            StringTokenizer st = new StringTokenizer(br.readLine());
            String[] arr = new String[n];

            for (int i = 0; i < n; i++) {
                arr[i] = st.nextToken();
            }

            st = new StringTokenizer(br.readLine());
            Map<String, Integer> map = new HashMap<>();

            for (int i = 0; i < n; i++) {
                map.put(st.nextToken(), i);
            }

            st = new StringTokenizer(br.readLine());
            String[] arr3 = new String[n];

            for (int i = 0; i < n; i++) {
                arr3[i] = st.nextToken();
            }

            for (int i = 0; i < n; i++) {
                sb.append(arr3[map.get(arr[i])]).append(" ");
            }

            sb.append("\n");
        }

        System.out.print(sb);
    }
}