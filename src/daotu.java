import java.util.*;
public class daotu {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine();
            String[] dao = s.split(" ");
            StringBuilder daoBuilder = new StringBuilder();
            for( String x : dao){
                String daoo = new StringBuilder(x).reverse().toString();
                daoBuilder.append(daoo).append(" "); 
            }
            System.out.println(daoBuilder.toString().trim());

        }
    }
}
