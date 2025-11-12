import java.math.BigInteger;
import java.util.*;
public class chiahet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine().trim();
            String[] a = s.split("\\s+");
            //System.out.println(a.length);
            int[] b = new int[a.length];
            for(int i = 0; i < a.length; i++){
                b[i] = Integer.parseInt(a[i]);
            }
            int demchan = 0;
            int demle = 0;
            for(int i = 0; i < b.length; i++){
                if(b[i] % 2 == 0){
                    demchan++;
                }
                else{
                    demle++;
                }
            } 
            if(demchan > demle && b.length % 2 == 0 || demchan < demle && b.length % 2 == 1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
