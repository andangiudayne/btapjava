import java.util.*;

public class dsc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<int[]> edges = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                int x = sc.nextInt();
                if (x == 1 && j > i) {
                    edges.add(new int[]{i, j});
                }
            }
        }

        // in ra theo dạng (u,v)
        for (int[] e : edges) {
            System.out.println("(" + e[0] + "," + e[1] + ")");
        }
    }
}