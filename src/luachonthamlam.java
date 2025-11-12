import java.util.*;
public class luachonthamlam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = sc.nextInt();
        if(( s == 0 && n > 1) || s > 9 * n){
            System.out.print("-1 -1");
            return;
        }
        if(n == 1 && s == 0){
            System.out.println("0 0");
            return;
        }
        int sum = s;
        StringBuilder  max = new StringBuilder();
        for( int i = 0; i < n; i++){
            if( sum >= 9){
                max = max.append("9");
                sum = sum - 9;
            }
            else{
                max.append(sum);
                sum = 0;
            }
        }
        StringBuilder min = new StringBuilder();
        for(int i = 0; i < n; i++){
            min.append("0");
        }
        for(int i = n - 1; i >= 0; i--){
            int add = Math.min(s, 9);
            min.setCharAt(i, (char)('0' + add));
            s = s - add;
        }
        if(min.charAt(0) == '0'){
            for(int i = 1; i < n; i++){
                if(min.charAt(i) > '0'){
                    min.setCharAt(i, (char)(min.charAt(i) - 1));
                    min.setCharAt(0, '1');
                    break;
                }
            }
        }
        System.out.printf(min+ " "+ max);

        
        
    }
}
