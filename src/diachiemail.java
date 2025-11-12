import java.util.*;
public class diachiemail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        HashMap<String,Integer>  dem = new HashMap<>();
        while(T-->0){
            String s = sc.nextLine();
            s = s.toLowerCase();
            String[] arr = s.trim().split("\\s+");
            String email = arr[arr.length - 1];
            for(int i = 0; i < arr.length - 1; i++){
                email = email + arr[i].charAt(0);
            }
            int tansuat = dem.getOrDefault(email, 0);
            dem.put(email, tansuat + 1);

            if (tansuat == 0) {
                System.out.println(email + "@ptit.edu.vn");
            } else {
                System.out.println(email + (tansuat + 1) + "@ptit.edu.vn");
            }


    }
    }
}
