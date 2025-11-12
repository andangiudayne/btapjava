import java.util.*;
public class hinhsao {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] dem = new int[n + 1];
            for(int i = 0; i < n - 1; i++){
                int u = sc.nextInt();
                int v = sc.nextInt();
                dem[u]++;
                dem[v]++;
            }
            int count = 0;
            int count2 = 0;
            for(int i = 1; i <= n; i++){
                if(dem[i] == n - 1){
                    count++;
                }
                else if(dem[i] == 1){
                    count2++;
                }
            }
            //System.out.println(count + " " + count2);
            if( count == 1 && count2 == n - 1){
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
}
