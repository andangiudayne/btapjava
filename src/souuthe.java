import java.util.*;

public class souuthe {
    public static String uuthe(String s){
        int n = s.length();
        if(s.charAt(0) == '0'){
            return "INVALID\n";
        }
        int demchan = 0;
        int demle = 0;
        for(int i = 0; i < n; i++){
            if(s.charAt(i)<'0' || s.charAt(i) > '9'){
                return "INVALID\n";
            }
            else if((s.charAt(i) - '0') % 2 == 0 ){
                demchan++;
            }
            else{
                demle++;
            }
        }
        if((demchan % 2 == 0 && demchan > demle ) || (demle % 2 !=0 && demle > demchan)){
            return "YES\n";
        }
        else{
            return "NO\n";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine().trim();
            System.out.print(uuthe(s));
        }
    }
}
