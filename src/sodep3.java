import java.util.*;

public class sodep3 {
    public static boolean isPrimeDigit(char c) {
        return c == '2' || c == '3' || c == '5' || c == '7';
    }

    public static boolean isBeautiful(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (!isPrimeDigit(s.charAt(i))) return false;
            if (s.charAt(i) != s.charAt(n - 1 - i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while (T-- > 0) {
            String s = sc.nextLine().trim();
            if (isBeautiful(s)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
