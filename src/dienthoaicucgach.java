import java.util.*;
public class dienthoaicucgach {
    public static String doi(String s){
        int n = s.length();
        StringBuilder transer = new StringBuilder(s);
        for(int i = 0; i < n; i++){
            if(s.charAt(i) == 'A' || s.charAt(i) == 'B' || s.charAt(i) == 'C'){
                transer.setCharAt(i, '2');
            }
            else if(s.charAt(i) == 'D' || s.charAt(i) == 'E' || s.charAt(i) == 'F'){
                transer.setCharAt(i, '3');
            }
            else if(s.charAt(i) == 'G' || s.charAt(i) == 'H' || s.charAt(i) == 'I'){
                transer.setCharAt(i, '4');
            }
            else if(s.charAt(i) == 'J' || s.charAt(i) == 'K' || s.charAt(i) == 'L'){
                transer.setCharAt(i, '5');
            }
            else if(s.charAt(i) == 'M' || s.charAt(i) == 'N' || s.charAt(i) == 'O'){
                transer.setCharAt(i, '6');
            }
            else if(s.charAt(i) == 'P' || s.charAt(i) == 'Q' || s.charAt(i) == 'R' || s.charAt(i) == 'S'){
                transer.setCharAt(i, '7');
            }
            else if(s.charAt(i) == 'T' || s.charAt(i) == 'U' || s.charAt(i) == 'V'){
                transer.setCharAt(i, '8');
            }
            else if(s.charAt(i) == 'W' || s.charAt(i) == 'X' || s.charAt(i) == 'Y' || s.charAt(i) == 'Z'){
                transer.setCharAt(i, '9');
            }
        }
        return transer.toString();
    }
    public static boolean check(String s){
        int n = s.length();
        for(int i = 0; i < n; i++){
            if(s.charAt(i) != s.charAt(n - i - 1)){
                return false;
            }
        }
        return true;
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine();
            s = s.toUpperCase();
            //System.out.println(s);
            s = doi(s);
            if(check(s)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }

        }
    }
}
