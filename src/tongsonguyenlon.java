import java.math.BigInteger;
import java.util.*;;
public class tongsonguyenlon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            BigInteger tong = a.add(b);
            System.out.println(tong);
        }
    }
}
