import java.util.*;
public class chuanhoaxauhoten1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine().toLowerCase();
            //System.out.println(s);
            String[] arr = s.trim().split("\\s+");
            for(int i = 0; i < arr.length; i++){
                arr[i] = Character.toUpperCase(arr[i].charAt(0)) + arr[i].substring(1);
            }
            for(int i = 0; i < arr.length; i++){
                System.out.print(arr[i] +" ");
            }
            System.out.println("");
        }
    }
}
