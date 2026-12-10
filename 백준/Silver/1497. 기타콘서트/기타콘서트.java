import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int m;
    static int maxSong = 0;
    static int min = Integer.MAX_VALUE;
    static String[][] possible;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        possible = new String[n][2];
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            possible[i][0] = st.nextToken();
            possible[i][1] = st.nextToken();
        }
        func(0, new boolean[m], 0, 0);
        System.out.println(min == Integer.MAX_VALUE ? -1 : min);
    }

    static void func(int start, boolean[] visited, int songCount, int count) {
        if(songCount > maxSong){
            maxSong = songCount;
            min = count;
        } else if(songCount == maxSong && count < min && songCount != 0){
            min = count;
        }
        if(count == n || start == n) return;
        for(int i = start; i < n; i++){
            int temp = 0;
            boolean[] tempVisited = visited.clone();
            for(int j = 0; j < possible[i][1].length(); j++){
                if(possible[i][1].charAt(j) == 'Y' && !tempVisited[j]){
                    tempVisited[j] = true;
                    temp++;
                }
            }
            func(i+1, tempVisited, songCount+temp, count+1);
        }
    }
}