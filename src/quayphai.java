import java.util.*;
public class quayphai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
                b[i] = a[i];
            }
            Arrays.sort(a);
            for(int i = 0; i < n; i++){
                if(b[i] == a[0]){
                    System.out.println(i);
                    break;
                }
            }
        }
    }
}
