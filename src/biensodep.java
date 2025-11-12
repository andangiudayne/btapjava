import java.util.*;
public class biensodep {
    static boolean check2(String s){
        if(s.charAt(0) == s.charAt(1) && s.charAt(1) == s.charAt(2) && s.charAt(2) == s.charAt( 3) && s.charAt(3) == s.charAt(4)){
            return true;
        }
        else{
            return false;
        }
    }
    static boolean check1(String s){
        for(int i = 0; i < s.length() - 1; i++){
            if(s.charAt(i) >= s.charAt(i + 1)){
                return false;
            }
        }
        return true;
    }
    static boolean check3(String s){
        if(s.charAt(0) == s.charAt(1) && s.charAt(1) == s.charAt(2)  && s.charAt(3) == s.charAt(4)){
            return true;
        }
        else{
            return false;
        }
    }
    static boolean check4(String s){
        for( int i = 0; i < s.length(); i++){
            if(s.charAt(i) != '6' && s.charAt(i) != '8'){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String bs = sc.nextLine();
            bs = bs.substring(5);
            bs = bs.replace(".", "");
            if(check1(bs) || check2(bs) || check3(bs) || check4(bs)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
