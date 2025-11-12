import java.util.*;
public class diemcanbang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-->0) {
            int n = sc.nextInt();
            int a[] = new int[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
            }
            int prefix[] = new int[n];
            prefix[0] = a[0];
            for(int i = 1; i < n; i++){
                prefix[i] = prefix[i-1] + a[i];
            }
            int tong = prefix[n-1];
            int ans = -1;
            for(int i = 0; i < n; i++){
                int l = prefix[i] - a[i]; 
                int r = tong - prefix[i];
                if( l == r){
                    ans = i + 1 ;
                    break;
                }
            }
            System.out.println(ans);
        }
    }
}
