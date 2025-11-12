import java.util.*;
public class uocngtolonnhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-->0) {
            long n = sc.nextLong();
            long ans = 0;
            for(int i = 2; i <= Math.sqrt(n); i++){
                while(n % i == 0){
                    ans = 1l * i;
                    n = n / i;
                }
            }
            if( n > 1){
                ans = n;
            }
            System.out.println(ans);
        }
    }
}
