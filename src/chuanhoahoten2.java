import java.util.*;
public class chuanhoahoten2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine().toLowerCase().trim();
            String[] arr = s.split("\\s+");
            for(int i = 1; i < arr.length; i++){
                arr[i] = Character.toUpperCase(arr[i].charAt(0)) + arr[i].substring(1);
            }
            arr[0] = arr[0].toUpperCase();
            for(int i = 1; i < arr.length; i++){
                if( i < arr.length - 1){
                    System.out.printf(arr[i] + " ");
                }
                else{
                    System.out.printf(arr[i] + ", ");
                }
            }
            System.out.println(arr[0]);
        }
    }
}
