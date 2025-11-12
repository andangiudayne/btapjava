import java.util.*;
public class biendoissangt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int buoc = 0;
            int s = sc.nextInt();
            int t = sc.nextInt();
            while( s < t){
                if( t % 2 == 0){
                    t = t / 2;
                }
                else{
                    t = t + 1;
                }
                buoc++;
            }
            buoc = buoc + (s - t);
            System.out.println(buoc);
        }
    }
}
