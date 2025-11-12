import java.util.*;
public class ktrasofibonaci {
    public static long[] fibonacci(){
        long fibo[] = new long[93];
        fibo[0] = 0;
        fibo[1] = 1;
        for(int i = 2; i <= 92; i++){
            fibo[i] = fibo[i-2] + fibo[i-1];
        }
        return fibo;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long fibo[] = fibonacci();
        int T = sc.nextInt();
        while(T-->0){
            long n = sc.nextLong();
            boolean check = false;
            for(int i = 0; i <= 92; i++){
                if(fibo[i] == n){
                    check = true;
                    break;
                }
                if (fibo[i] > n) { break; }
            }
            if(check == true){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
