import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String[] input = br.readLine().split("\\.");
            map.put(input[1], map.getOrDefault(input[1], 0) + 1);
        }
        String[] sorted = map.keySet().toArray(new String[0]);
        Arrays.sort(sorted);
        for (String s : sorted) {
            System.out.println(s + " " + map.get(s));
        }


    }
}