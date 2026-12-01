import java.io.*;
import java.util.*;

public class Main {

    static char[][] arr;
    static char[][] ans;
    static int cnt;

    public static boolean check(int r, int c) {
        return arr[r][c] == ans[r][c];
    }

    public static void convert(int r, int c) {
        for (int i = r; i < r + 3; i++) {
            for (int j = c; j < c + 3; j++) {
                arr[i][j] = arr[i][j] == '0' ? '1' : '0';
            }
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        arr = new char[n][m];
        ans = new char[n][m];

        for (int i = 0; i < n; i++) {
            String temp = br.readLine();
            for (int j = 0; j < m; j++) {
                arr[i][j] = temp.charAt(j);
            }
        }

        for (int i = 0; i < n; i++) {
            String temp = br.readLine();
            for (int j = 0; j < m; j++) {
                ans[i][j] = temp.charAt(j);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!check(i, j)) {
                    if (i + 2 >= n || j + 2 >= m) {
                        System.out.println(-1);
                        return;
                    }
                    ++cnt;
                    convert(i, j);
                }
            }
        }
        System.out.println(cnt);
    }
}
