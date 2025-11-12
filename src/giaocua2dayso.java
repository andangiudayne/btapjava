import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class giaocua2dayso {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Set<Integer> a = new HashSet<>();
        Set<Integer> b = new HashSet<>();
        for(int i = 0 ; i < n; i++){
            a.add(sc.nextInt());
        }
        for(int i = 0 ; i < m ; i++){
            b.add(sc.nextInt());
        }
        Set<Integer> c = new TreeSet();
        for(int x : a){
            if(b.contains(x)){
                c.add(x);
            }
        }
        for( int x : c){
            System.out.print(x + " ");
        } 
    }

    
}
