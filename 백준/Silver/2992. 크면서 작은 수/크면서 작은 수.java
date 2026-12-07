import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        char[] arr = br.readLine().toCharArray();
        int n = arr.length;

        int i = n - 2;

        while(i >= 0 && arr[i] >= arr[i + 1]){
            i--;
        }

        if(i < 0){
            System.out.println(0);
            return;
        }

        int j = n - 1;

        while(arr[i] >= arr[j]){
            j--;
        }

        swap(arr, i, j);

        int left = i + 1;
        int right = n - 1;

        while(left < right){
            swap(arr, left++, right--);
        }

        System.out.println(arr);
    }

    static void swap(char[] arr, int i, int j){
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}