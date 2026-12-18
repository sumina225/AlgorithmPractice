import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        String[] arr = new String[n];
        int[] count = new int[4]; // A, C, G, T
        for(int i = 0; i < n; i++) {
            arr[i] = br.readLine();
        }
        StringBuilder sb = new StringBuilder();
        int sum = 0;
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(arr[j].charAt(i) == 'A') {
                    count[0]++;
                } else if(arr[j].charAt(i) == 'C') {
                    count[1]++;
                } else if(arr[j].charAt(i) == 'G') {
                    count[2]++;
                } else if(arr[j].charAt(i) == 'T') {
                    count[3]++;
                }
            }
            int max = 0;
            int index = 0;
            for(int j = 0; j < 4; j++) {
                if(max < count[j]) {
                    max = count[j];
                    index = j;
                }
            }
            if(index == 0) {
                sb.append("A");
            } else if(index == 1) {
                sb.append("C");
            } else if(index == 2) {
                sb.append("G");
            } else {
                sb.append("T");
            }
            sum += n-max;
            Arrays.fill(count, 0);
        }
        System.out.println(sb.toString());
        System.out.println(sum);
    }
}