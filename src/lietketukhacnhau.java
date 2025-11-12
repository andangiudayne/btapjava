import java.io.File;
import java.util.*;
public class lietketukhacnhau {
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(new File("D:\\codejava\\project1\\src\\VANBAN.in"));
            Set<String> set = new TreeSet<>();
            while(sc.hasNextLine()){
                String s = sc.nextLine().toLowerCase()+" ";
                String[] words = s.trim().split("\\s+");
                for(String x : words){
                    if(!x.isEmpty()){
                        set.add(x);
                    }
                }
            }
            for(String x : set){
                    System.out.println(x);
                }
        }
        catch(Exception exception){
            System.out.println("Không đọc được file");
        }
    }
}
