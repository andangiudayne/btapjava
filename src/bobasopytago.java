import java.util.*;
public class bobasopytago {
    static boolean check(long a[]){
        //int j = 0;
        //int k = a.length - 1;
        for(int i = a.length - 1; i >= 2; i--){
            int j = 0;
            int k = i - 1;
            while(j < k){
                long x = a[j] + a[k];
                if( x == a[i]){
                    return true;
                }
                if( x > a[i]){
                    k--;
                }
                else{
                    j++;
                }
            }
        }
        return false;
    }
    static long bp(long x){
        return x * x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int i = 0; i < n; i++){
                a[i] = bp(sc.nextInt());
            }
            if(check(a)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }   
    }
}
