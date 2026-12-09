import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int k = Integer.parseInt(br.readLine());
        char[] signs = new char[k];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < k; i++) {
            signs[i] = st.nextToken().charAt(0);
        }

        System.out.println(build(signs, true));
        System.out.println(build(signs, false));
    }

    static String build(char[] signs, boolean findMax) {
        char[] digits = new char[signs.length + 1];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (char) (findMax ? '9' - i : '0' + i);
        }

        char reverseSign = findMax ? '<' : '>';
        int start = 0;

        for (int end = 0; end < digits.length; end++) {
            if (end < signs.length && signs[end] == reverseSign) {
                continue; // 같은 부등호가 이어지면 구간을 더 늘림
            }

            int left = start;
            int right = end;
            while (left < right) {
                char temp = digits[left];
                digits[left] = digits[right];
                digits[right] = temp;
                left++;
                right--;
            }

            start = end + 1;
        }

        return new String(digits);
    }
}