import java.util.*;
public class loaibo100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-- > 0){
            String s = sc.nextLine();
            int max = 0;
            int n = s.length();
            int i = 0;
            while(i + 2 < n){
                if(s.charAt(i) == '1' && s.charAt(i+1) == '0' && s.charAt(i+2) == '0'){
                    int l = i;
                    int r = i + 2;
                    while(l - 1 >= 0 && s.charAt(l - 1) == '1') l--; 
                    while(r + 1 < n && s.charAt(r + 1) == '0') r++;   
                    int len = r - l + 1;
                    if(len > max) max = len;
                    i = r + 1;
                } else {
                    i++;
                }
            }
            System.out.println(max);
        }
    }
}
