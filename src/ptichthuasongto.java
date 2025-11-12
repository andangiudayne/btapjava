import java.util.*;
public class ptichthuasongto {
    public static void ptich(int n){
        for(int i = 2; i <= Math.sqrt(n); i++){
            int dem = 0;
            while (n % i == 0) {
                dem = dem + 1;
                n = n / i;
            }
            if(dem > 0){
                System.out.printf(i + "(%d) ",dem);
            }
        }
        if( n > 1){
            System.out.printf(n + "(1)");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for(int t = 1; t <= T; t++ ){
            int n = sc.nextInt();
            System.out.printf("Test %d: ", t);
            ptich(n);
            System.out.print("\n");
        }
    }
}
