import java.io.File;
import java.util.*;
public class tachdoitinhtong {
    static String add(String a, String b){
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int nho = 0;
        int x,y;
        while(i >= 0 || j >= 0 || nho > 0){
            if(i >= 0){
                x = a.charAt(i) -'0';
            }
            else{
                x = 0;
            }
            if( j >= 0){
                y = b.charAt(j) - '0';
            }
            else{
                y = 0;
            }
            int tong = x + y + nho;
            sb.append(tong % 10);
            nho = tong / 10;
            i--;
            j--;
        }
        

        return sb.reverse().toString();
    }
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(new File("DATA.in"));
            String s = sc.nextLine();
            while(s.length() > 1){
            String a = s.substring(0,s.length()/2);
            String b = s.substring(s.length()/2);
            s    = add(a, b);
        }
        System.out.println(s);
        }
        catch(Exception exception){
        }
    }
}
