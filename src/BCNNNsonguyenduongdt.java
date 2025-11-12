import java.math.BigInteger;
import java.util.*;
public class BCNNNsonguyenduongdt {
    public static BigInteger lcm(BigInteger a, BigInteger b){
        return a.multiply(b).divide(a.gcd(b));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        BigInteger[] precomputed = new BigInteger[101];
        precomputed[1] = BigInteger.ONE;
        for (int i = 2; i <= 100; i++) {
            precomputed[i] = lcm(precomputed[i - 1], BigInteger.valueOf(i));
        }
        while (T-- > 0) {
            int n = sc.nextInt();
            System.out.println(precomputed[n]);
        }

    }
}
