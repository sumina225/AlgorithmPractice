import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static char[][] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new char[n][n];

        for (int row = 0; row < n; row++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int col = 0; col < n; col++) {
                arr[row][col] = st.nextToken().charAt(0);
            }
        }

        System.out.println(install(0, 0) ? "YES" : "NO");
    }

    static boolean install(int count, int start) {
        if (count == 3) {
            return isSafe();
        }

        for (int index = start; index < n * n; index++) {
            int row = index / n;
            int col = index % n;

            if (arr[row][col] != 'X') {
                continue;
            }

            arr[row][col] = 'O';
            boolean safe = install(count + 1, index + 1);
            arr[row][col] = 'X';

            if (safe) {
                return true;
            }
        }

        return false;
    }

    static boolean isSafe() {
        for (int i = 0; i < n; i++) {
            // i행은 오른쪽으로, i열은 아래쪽으로 검사한다.
            if (canSeeStudent(i, 0, 0, 1) || canSeeStudent(0, i, 1, 0)) {
                return false;
            }
        }

        return true;
    }

    static boolean canSeeStudent(int row, int col, int dr, int dc) {
        boolean hasTeacher = false;
        boolean hasStudent = false;

        for (int step = 0; step < n; step++) {
            char cell = arr[row][col];

            if (cell == 'O') {
                hasTeacher = false;
                hasStudent = false;
            } else if (cell == 'T') {
                hasTeacher = true;
            } else if (cell == 'S') {
                hasStudent = true;
            }

            if (hasTeacher && hasStudent) {
                return true;
            }

            row += dr;
            col += dc;
        }

        return false;
    }
}