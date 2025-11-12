import java.util.*;
public class tapturiengcua2xau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            TreeSet<String> set1 = new TreeSet<>();
            TreeSet<String> set2 = new TreeSet<>();
            String[] arr1 = s1.trim().split("\\s+");
            String[] arr2 = s2.trim().split("\\s+");
            for( String x : arr1 ){
                set1.add(x);
            }
            for(String x : arr2){
                set2.add(x);
            }
            for(String x : set1){
                if(!set2.contains(x)){
                    System.out.print(x+" ");
                }
            }
            System.out.println("");

        }
    }
}
