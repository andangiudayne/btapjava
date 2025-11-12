import java.io.File;
import java.util.*;
public class docfilevanban {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("DATA.in"));
            while(sc.hasNextLine()){
                String s = sc.nextLine();
                System.out.println(s);
                //String[] word = s.trim().split("\\s+");
                //for(String x : word ){
                 //   System.out.print(x + " ");
                //}
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
