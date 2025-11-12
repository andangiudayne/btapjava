import java.util.*;
public class tinhsofibonacci {
    public static long[] fibonacci(){
        long fibo[] = new long[93];
        fibo[1] = 1;
        fibo[2] = 1;
        for(int i = 3; i <= 92; i++){
            fibo[i] = fibo[i-1] + fibo[i - 2];
        }
        return fibo;
    }
    public static void main(String[] args) {
        long fibo[] = fibonacci();
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-->0) {
            int n = sc.nextInt();
            System.out.println(fibo[n]);
        }
    }
}
