import java.util.*;
public class catdoi {
    public static String chiadoi(String s){
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        for(int i = 0; i < n; i++){
            if(s.charAt(i)== '0'){
                sb.setCharAt(i, '0');
            }
            else if(s.charAt(i)== '1'){
                sb.setCharAt(i, '1');
            }
            else if(s.charAt(i)== '8'){
                sb.setCharAt(i, '0');
            }
            else if(s.charAt(i) == '9'){
                sb.setCharAt(i, '0');
            }
            else{
                return "INVALID";
            }
        }
         return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine().trim();
            String kqua = chiadoi(s);
            if(kqua.equals("INVALID")){
                System.out.println(kqua);
            }
            else{
                kqua = kqua.replaceFirst("^0+", "");
                if(kqua.isEmpty()){
                    kqua = "INVALID";
                }
                System.out.println(kqua);
            }
        }
    }
}
