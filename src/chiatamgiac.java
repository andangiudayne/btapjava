import java.util.*;
public class chiatamgiac {
    public static void chia(int n, int h){
        double ans;
        for(int i = 1; i < n; i++){
            ans = (double)(h * Math.sqrt(i)/ Math.sqrt(n));
            System.out.printf("%.6f ",ans);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            int h = sc.nextInt();
            chia(n, h);
            System.out.println("");
        }
    }
}
