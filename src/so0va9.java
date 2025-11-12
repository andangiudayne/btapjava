import java.util.*;
public class so0va9 {
    static String tim(int n){
        List<String> list = new ArrayList<>();
        list.add("9");
        for(int i = 0; i < list.size(); i++){
            String s = list.get(i);
            long num = Long.parseLong(s);
            if(num % n == 0){
                return s;
            }
            list.add(s + "0");
            list.add(s + "9");
        }
        return "";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            System.out.println(tim(n));
        }
    }
}
