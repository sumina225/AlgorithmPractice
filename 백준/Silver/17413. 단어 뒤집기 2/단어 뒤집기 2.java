import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] arr = br.readLine().toCharArray();

        boolean inTag = false;
        int start = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '<') {
                reverse(arr, start, i - 1);
                inTag = true;
            } else if (arr[i] == '>') {
                inTag = false;
                start = i + 1;
            } else if (arr[i] == ' ' && !inTag) {
                reverse(arr, start, i - 1);
                start = i + 1;
            }
        }

        reverse(arr, start, arr.length - 1);

        System.out.println(arr);
    }

    static void reverse(char[] arr, int left, int right) {
        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}