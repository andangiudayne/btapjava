import java.math.BigInteger;
import java.util.*;;
public class boichungnhonhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            BigInteger gcdab = a.gcd(b);
            BigInteger lcm = a.divide(gcdab).multiply(b);
            System.out.println(lcm);

        }
    }
}
