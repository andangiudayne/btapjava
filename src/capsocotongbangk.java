import java.util.*;
public class capsocotongbangk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            long k = sc.nextLong();
            long[] a = new long[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextLong();
            }
            Map<Long,Long> map = new HashMap<>();
            long tong = 0;
            for(long x : a){
                if(map.containsKey(k - x)){
                    tong = tong + map.get(k - x);
                }
                map.put(x, map.getOrDefault(x, 0L) + 1);
            }
            System.out.println(tong);
        }
    }
}
