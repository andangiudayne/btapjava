import java.util.*;

public class khaibaolophcn {
    public static String chuanhoa(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toUpperCase(s.charAt(0)));
        for (int i = 1; i < s.length(); i++) {
            sb.append(Character.toLowerCase(s.charAt(i)));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dai = sc.nextInt();
        int rong = sc.nextInt();
        String s = sc.next();

        if (dai <= 0 || rong <= 0) {
            System.out.println("INVALID");
        } else {
            int cv = (dai + rong) * 2;
            int dt = dai * rong;
            System.out.println(cv + " " + dt + " " + chuanhoa(s));
        }
    }
}
