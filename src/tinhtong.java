import java.io.File;
import java.util.Scanner;

public class tinhtong {

    static boolean check(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }

       
        try {
            Integer.parseInt(s);
            return true; 
        } catch (NumberFormatException e) {
            return false; 
        }
    }

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("DATA.in"));
            long tong = 0; 
            while (sc.hasNext()) {
                String token = sc.next(); 

                if (check(token)) {
                    int so = Integer.parseInt(token);
                    tong = tong + so;
                }
            }
            System.out.println(tong);
        } catch (Exception e) {
            e.printStackTrace(); // 
        }
    }
}