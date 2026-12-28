import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] nums = new int[n];
        int[] move = new int[n];
        int[] temp = new int[n];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            move[i] = Integer.parseInt(st.nextToken()) - 1;
        }

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < n; j++) {
                temp[move[j]] = nums[j];
            }

            int[] swap = nums;
            nums = temp;
            temp = swap;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(nums[i]).append(" ");
        }

        sb.setLength(sb.length() - 1);
        System.out.println(sb);
    }
}