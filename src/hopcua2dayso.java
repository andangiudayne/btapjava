import java.util.*;
public class hopcua2dayso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Set<Integer> hop = new TreeSet<>(); 
        for( int i = 0; i < n ; i++){   
            int x = sc.nextInt();
            hop.add(x);
        }
        for(int i = 0; i < m; i++){
            int y = sc.nextInt();
            hop.add(y);
        }
        for(int x : hop){
            System.out.print(x + " ");
        }
        
    }
}
