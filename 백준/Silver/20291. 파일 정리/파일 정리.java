import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String s = br.readLine();
            String ext = s.substring(s.indexOf('.') + 1);

            map.put(ext, map.getOrDefault(ext, 0) + 1);
        }

        String[] sorted = map.keySet().toArray(new String[0]);
        Arrays.sort(sorted);

        StringBuilder sb = new StringBuilder();

        for (String s : sorted) {
            sb.append(s).append(" ").append(map.get(s)).append("\n");
        }

        System.out.print(sb);
    }
}