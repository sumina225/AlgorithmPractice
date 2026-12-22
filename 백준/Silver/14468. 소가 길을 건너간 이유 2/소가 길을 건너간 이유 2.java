import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int count = 0;

        for (char a = 'A'; a <= 'Z'; a++) {
            int start = s.indexOf(a);
            int end = s.lastIndexOf(a);

            for (char b = (char) (a + 1); b <= 'Z'; b++) {
                int bStart = s.indexOf(b);
                int bEnd = s.lastIndexOf(b);

                if ((start < bStart && bStart < end && end < bEnd)
                        || (bStart < start && start < bEnd && bEnd < end)) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}