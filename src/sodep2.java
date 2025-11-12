import java.util.*;
public class sodep2 {
    public static boolean check(String s){
        int n = s.length();
        int tong = 0;
        for(int i = 0; i < n; i++){
            tong = tong + (s.charAt(i) - '0');
        }
        if(tong % 10 == 0 && s.charAt(n-1) == '8'){
            return true;
        }
        else{
            return false;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int T = Integer.parseInt(sc.nextLine());
        while (T-->0) {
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
