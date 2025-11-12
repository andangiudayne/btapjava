import java.util.*;
public class tinhtongnsonduong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-->0){
            int n = sc.nextInt();
            long s = 1l * (n + 1 ) * n / 2;
            System.out.println(s);
        }
    }
}
