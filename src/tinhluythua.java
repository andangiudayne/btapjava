import java.util.*;
public class tinhluythua {
    public static long MOD = 1000000007;
    public static long lthua(long a, long b){
        if(b == 0){
            return 1;
        }
        else{
            long x = lthua(a, b/2);
            if(b % 2 == 1){
                return (((x % MOD) * (x%MOD)) % MOD * (a%MOD)) % MOD;
            }
            else{
                return ((x % MOD) * (x%MOD)) % MOD;
            }
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            long a = sc.nextLong();
            long b = sc.nextLong();
            if(a == 0 && b == 0){
                break;
            }
            else{
                System.out.println(lthua(a, b));
            }
        }
    }
}
