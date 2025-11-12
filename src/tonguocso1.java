import java.util.*;
public class tonguocso1 {
    static int ngto[] = new int[2000006];
    public static void sntnn() {
        for(int i = 2; i < 2000006; i++){
            ngto[i] = i;
        }
        for(int i = 2; i * i < 2000006; i++){
            if(ngto[i] == i){
                for(int j = i * i; j < 2000006; j = j + i ){
                    if(ngto[j] == j){
                        ngto[j] = i;
                    }
                }
            }
        }
    }
    public static long tong(int x){
        long sum = 0;
        while (x > 1) {
            sum += ngto[x];
            x /= ngto[x];            
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sntnn();
        int n = sc.nextInt();
        long sum = 0;
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            sum += tong(x);
        }
        System.out.print(sum);
    }
    
}
