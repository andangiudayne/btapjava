import java.util.*;
import java.math.BigInteger;

public class uocsochunglonnhat  {
    public static long gcd(long x, long y) {
        while (y != 0) {
            long tmp = x % y;
            x = y;
            y = tmp;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while (T-- > 0) {
            long a = Long.parseLong(sc.nextLine());
            BigInteger b = new BigInteger(sc.nextLine());
            long bmod = b.mod(BigInteger.valueOf(a)).longValue();
            System.out.println(gcd(a, bmod));
        }
    }
}
