import java.util.*;
public class xaukhacnhaudainhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine();
            String s1 = sc.nextLine();
            if(s.equals(s1)){
                System.out.println("-1");
            }
            else{
                System.out.println(Math.max(s1.length(),s.length()));
            }
        }
    }
}
