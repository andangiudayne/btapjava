import java.util.*;

public class chiahetcho11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while (T-- > 0) {
            String N = sc.nextLine().trim();
            int oddSum = 0, evenSum = 0;
            for (int i = 0; i < N.length(); i++) {
                int digit = N.charAt(i) - '0';
                if (i % 2 == 0) {
                    oddSum += digit;
                } else {
                    evenSum += digit;
                }
            }
            if (Math.abs(oddSum - evenSum) % 11 == 0)
                System.out.println(1);
            else
                System.out.println(0);
        }
    }
}
