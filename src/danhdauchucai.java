import java.util.*;
public class danhdauchucai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] dem = new int[256];
        String s = sc.nextLine();
        for(int i = 0; i < s.length(); i++){
            dem[s.charAt(i)]++;
        }
        int dem1 = 0;
        for(int i = 0; i < 256; i++){
            if(dem[i] > 0 ){
                dem1++;
            }
        }
        System.out.print(dem1);
    }
}
