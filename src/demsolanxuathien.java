import java.util.*;
public class demsolanxuathien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for(int t = 1; t <= T; t++){
            int n = sc.nextInt();
            int a[] = new int[100005];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
            }
            int dem[] = new int[100005];
            for(int i = 0; i < n; i++){
                dem[a[i]]++;
            }
            System.out.printf("Test %d:\n", t);
            for(int i = 0; i < n; i++){
                if(dem[a[i]] > 0){
                    System.out.println(a[i] + " " + "xuat hien " + dem[a[i]] +" lan");
                }
                dem[a[i]] = 0;
            }

        }
    }
}
