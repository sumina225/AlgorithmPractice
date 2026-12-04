import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int[] tree;

    static int init(int node, int start, int end) {
        if (start == end) {
            return tree[node] = 1;
        }

        int mid = (start + end) / 2;

        return tree[node] =
                init(node * 2, start, mid)
                + init(node * 2 + 1, mid + 1, end);
    }

    static int remove(int node, int start, int end, int rank) {
        tree[node]--;

        if (start == end) {
            return start;
        }

        int mid = (start + end) / 2;

        if (rank <= tree[node * 2]) {
            return remove(node * 2, start, mid, rank);
        } else {
            return remove(node * 2 + 1, mid + 1, end,
                    rank - tree[node * 2]);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        tree = new int[n * 4];
        init(1, 1, n);

        int idx = 0;
        int count = 0;
        boolean reverse = false;

        for (int size = n; size > 0; size--) {

            if (!reverse) {
                idx = (idx + k - 1) % size;
            } else {
                idx = Math.floorMod(idx - k, size);
            }

            sb.append(remove(1, 1, n, idx + 1)).append('\n');

            if (++count == m) {
                reverse = !reverse;
                count = 0;
            }
        }

        System.out.print(sb);
    }
}