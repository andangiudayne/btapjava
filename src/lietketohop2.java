import java.util.*;;
public class lietketohop2 {
    static int n,k;
    static int[] a;
    static void in(){
        for(int i = 1; i <= k; i++){
            System.out.print(a[i]);
        }
        System.out.print(" ");
    }
    static boolean sinh(){
        int i = k;
        while(i > 0 && a[i] == n + i - k){
            i--;
        }
        if(i == 0){
            return false;
        }
        a[i]++;
        for(int j = i + 1; j <= k; j++){
            a[j] = a[j - 1] + 1;
        }
        return true;
    }
    static long th(int n, int k){
        if(k > n){
            return 0;
        }
        if( k == 0 || k == n){
            return 1;
        }
        long res = 1;
        for(int i = 1; i <= k; i++){
            res = res * (n - i + 1)/ i;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        a = new int[n + 1];
        for(int i = 1; i <= k; i++){
            a[i]=i;
        }
        in();
        while(sinh()){
            in();
        }
        System.out.println("");
        System.out.println("Tong cong co " + th(n,k)+" to hop");
    }
}
