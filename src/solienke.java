import java.util.*;
public class solienke {
    public static boolean check(String s){
        int n = s.length();
        for(int i = 0; i < n; i++){
            if(i < n - 1){
                if(Math.abs((s.charAt(i)- '0') - (s.charAt(i+1) - '0')) != 1){
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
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
