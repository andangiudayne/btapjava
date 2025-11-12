import java.math.BigInteger;
import java.util.*;
public class hieu2songuyenlon2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BigInteger a = sc.nextBigInteger();
        BigInteger b = sc.nextBigInteger();
        BigInteger kqua = a.subtract(b);
        System.out.println(kqua); 
    }
}
