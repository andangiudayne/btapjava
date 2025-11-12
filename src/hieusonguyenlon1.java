import java.math.BigInteger;
import java.util.*;
public class hieusonguyenlon1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String a = sc.next();
            String b = sc.next();
            if(a.length() == 0){
                a = "0";
            }
            if(b.length() == 0){
                b = "0";
            }
            int len = Math.max(a.length(), b.length());
            BigInteger A = new BigInteger(a);
            BigInteger B = new BigInteger(b);
            String kqua = A.subtract(B).abs().toString();
            while(len - kqua.length() > 0){
                kqua = "0" + kqua;
            }
            System.out.println(kqua);
        }
    }
}
