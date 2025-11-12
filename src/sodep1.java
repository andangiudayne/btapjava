import java.util.*;

public class sodep1 {
    public static boolean isBeautiful(String s) {
        int len = s.length();
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if ((c - '0') % 2 != 0) return false;
            if (c != s.charAt(len - 1 - i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while (T-- > 0) {
            String n = sc.nextLine().trim();
            if (isBeautiful(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
