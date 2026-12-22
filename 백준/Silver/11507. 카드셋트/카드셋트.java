import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        int[] arr = new int[4];
        Arrays.fill(arr, 13);

        boolean[][] visited = new boolean[4][14];
        String type = "PKHT";

        for (int i = 0; i < s.length(); i += 3) {
            int idx = type.indexOf(s.charAt(i));
            int num = (s.charAt(i + 1) - '0') * 10
                    + (s.charAt(i + 2) - '0');

            if (visited[idx][num]) {
                System.out.println("GRESKA");
                return;
            }

            visited[idx][num] = true;
            arr[idx]--;
        }

        System.out.println(arr[0] + " " + arr[1] + " "
                         + arr[2] + " " + arr[3]);
    }
}