import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        String king = st.nextToken();
        String stone = st.nextToken();
        int n = Integer.parseInt(st.nextToken());
        String[] arr = {"R", "L", "B", "T", "RT", "LT", "LB", "RB"};
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], i);
        }
        int[] dr = {1, -1, 0, 0, 1, -1, -1, 1};
        int[] dc = {0, 0, -1, 1, 1, 1, -1, -1};
        int[] kingPos = new int[2];
        int[] stonePos = new int[2];
        kingPos[0] = king.charAt(0) - 'A';
        kingPos[1] = king.charAt(1) - '0';
        stonePos[0] = stone.charAt(0) - 'A';
        stonePos[1] = stone.charAt(1) - '0';
        for(int i = 0; i < n; i++){
            String move = br.readLine();
            int r = kingPos[0] + dr[map.get(move)];
            int c = kingPos[1] + dc[map.get(move)];
            if(r >= 0 && r < 8 && c >= 1 && c <= 8){
                if(r == stonePos[0] && c == stonePos[1]) {
                    int stoneR = stonePos[0] + dr[map.get(move)];
                    int stoneC = stonePos[1] + dc[map.get(move)];
                    if(stoneR >= 0 && stoneR < 8 && stoneC >= 1 && stoneC <= 8){
                        kingPos[0] = r;
                        kingPos[1] = c;
                        stonePos[0] = stoneR;
                        stonePos[1] = stoneC;
                    }
                } else {
                    kingPos[0] = r;
                    kingPos[1] = c;
                }
            }
        }
        char kingC1 = (char)('A' + kingPos[0]);

        char stoneC1 = (char)('A' + stonePos[0]);
        System.out.println("" + kingC1 + kingPos[1]);
        System.out.println("" + stoneC1 + stonePos[1]);

    }
}