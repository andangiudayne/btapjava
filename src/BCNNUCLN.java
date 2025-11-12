import java.util.*;
public class BCNNUCLN {
    public static int gcd(int a, int b){
        while( b != 0){
            int temp = a % b;
            a = b;
            b = temp; 
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int a = sc.nextInt() , b = sc.nextInt();
            long tich = 1l * a * b;
            int UCLN = gcd(a, b);
            long BCNN = tich / UCLN;
            System.out.println(BCNN+" "+UCLN);

        }
    }
}
