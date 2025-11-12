import java.util.*;
public class xaudaydu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine().trim();
            int k = Integer.parseInt(sc.nextLine());
            int[] dem = new int[256];
            for(int i = 0; i < s.length(); i++){
                dem[s.charAt(i)]++;
            }
            int dem1 = 0;
            for(int i = 0; i < 256;i++){
                if(dem[i] > 0){
                    dem1++;
                    dem[i] = 0;
                }
            }
            if(26 - dem1 > k ){
                System.out.println("NO");
            }else{
                System.out.println("YES");
            }
        }
    }
}
