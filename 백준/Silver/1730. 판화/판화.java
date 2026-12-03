import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();
        char[][] arr = new char[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(arr[i], '.');
        }
        int[] pos = new int[2];
        for(int i = 0; i < s.length(); i++) {
            switch(s.charAt(i)) {
                case 'L':
                    if(pos[0] != 0) {
                        pos[0]--;
                        if(arr[pos[1]][pos[0]] == '|'){
                            arr[pos[1]][pos[0]] = '+';
                        } else if(arr[pos[1]][pos[0]] != '+') {
                            arr[pos[1]][pos[0]] = '-';
                        }
                        if(arr[pos[1]][pos[0] + 1] == '|'){
                            arr[pos[1]][pos[0] + 1] = '+';
                        } else if(arr[pos[1]][pos[0] + 1] != '+') {
                            arr[pos[1]][pos[0] + 1] = '-';
                        }
                    }
                    break;
                case 'R':
                    if(pos[0] != n - 1) {
                        pos[0]++;
                        if(arr[pos[1]][pos[0]] == '|'){
                            arr[pos[1]][pos[0]] = '+';
                        } else if(arr[pos[1]][pos[0]] != '+'){
                            arr[pos[1]][pos[0]] = '-';
                        }
                        if(arr[pos[1]][pos[0] - 1] == '|'){
                            arr[pos[1]][pos[0] - 1] = '+';
                        }else if(arr[pos[1]][pos[0] - 1] != '+'){
                            arr[pos[1]][pos[0] - 1] = '-';
                        }
                    }
                    break;
                case 'D':
                    if(pos[1] != n - 1) {
                        pos[1]++;
                        if(arr[pos[1] - 1][pos[0]] == '-'){
                            arr[pos[1] - 1][pos[0]] = '+';
                        } else if(arr[pos[1] - 1][pos[0]] != '+'){
                            arr[pos[1] - 1][pos[0]] = '|';
                        }
                        if(arr[pos[1]][pos[0]] == '-'){
                            arr[pos[1]][pos[0]] = '+';
                        } else if(arr[pos[1]][pos[0]] != '+'){
                            arr[pos[1]][pos[0]] = '|';
                        }
                    }
                    break;
                case 'U':
                    if(pos[1] != 0) {
                        pos[1]--;
                        if(arr[pos[1] + 1][pos[0]] == '-'){
                            arr[pos[1] + 1][pos[0]] = '+';
                        } else if(arr[pos[1] + 1][pos[0]] != '+'){
                            arr[pos[1] + 1][pos[0]] = '|';
                        }
                        if(arr[pos[1]][pos[0]] == '-'){
                            arr[pos[1]][pos[0]] = '+';
                        } else if(arr[pos[1]][pos[0]] != '+'){
                            arr[pos[1]][pos[0]] = '|';
                        }
                    }
                    break;
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}