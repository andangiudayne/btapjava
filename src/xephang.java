import java.util.*;
public class xephang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Integer[][] a = new Integer[n][2];
        for(int i = 0; i < n; i++){
            a[i][0] = sc.nextInt();
            a[i][1] = sc.nextInt();
        }
        Arrays.sort(a,new Comparator<Integer[]>(){
            @Override
            public int compare(Integer a[], Integer a2[]){
                if(a[0] != a2[0]){
                    return Integer.compare(a[0], a2[0]);
                }
                else{
                    return Integer.compare(a[1], a2[0]);
                }
            }
        });
        int end = 0;
        for(int i = 0; i < n; i++){
            int dau = a[i][0];
            int kthuc = a[i][1];
            if( dau > end){
                end = dau + kthuc;
            }
            else{
                end = end + kthuc;
            }
        }
        System.out.print(end);
    }
}
