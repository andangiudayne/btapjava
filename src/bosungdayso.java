import java.util.*;
public class bosungdayso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean check = true;
        int maxx = 0;
        int a[] = new int[205];
        int dem[] = new int[205];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
            dem[a[i]]++;
            maxx = a[n-1];
        }
        for(int i = 1; i <= maxx; i++){
            if(dem[i] == 0){
                System.out.println(i);
                check = false;
            }
        }
        if(check == true){
            System.out.println("Excellent!");
        }

    }
}
