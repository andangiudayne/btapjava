import java.util.*;
public class sokolienke {
    public static boolean check(String s){
        int n = s.length();
        int tong = 0;
        for( int i = 0; i < n; i++){
            tong = tong + (s.charAt(i) - '0');
            if( i < n-1){
                if(s.charAt(i) == s.charAt(i+1)){
                    return false;
                }
                if(Math.abs((s.charAt(i) - '0') - (s.charAt(i+1)-'0')) != 2){
                    return false;
                }
            }
        }
        return tong % 10 == 0;
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T--> 0){
            String s = sc.nextLine().trim();
            if(check(s)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
