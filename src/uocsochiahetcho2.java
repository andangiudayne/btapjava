import java.util.*;
public class uocsochiahetcho2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            int dem = 0;
            for(int i = 1; i <=Math.sqrt(n); i++){
               if(n % i == 0){
                //System.out.println(i);
                    if(i % 2 == 0){
                        //System.out.println(i);
                        dem++;
                    }   
                    if(n/i % 2 == 0 && n / i != i){
                        //System.out.println(n/i);
                        dem++;
                    }

               }
            }
            System.out.println(dem);
        }
    }
}
