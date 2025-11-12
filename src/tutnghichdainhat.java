import java.io.File;
import java.util.*;
public class tutnghichdainhat {
    static boolean check(String s){
        for(int i =0; i < s.length()/2; i++){
            if(s.charAt(i) != s.charAt(s.length() - 1 - i)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        //try{
        //Scanner sc = new Scanner(new File("D:\\codejava\\project1\\src\\VANBAN.in"));
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map = new LinkedHashMap<>();
        int max = -1;
        while(sc.hasNext()){
            String x = sc.next();
            if(map.isEmpty()){
                map.put(x, map.getOrDefault(x, 0) + 1);
                max = x.length();
            }
            else if(check(x) && x.length() == max){
                map.put(x, map.getOrDefault(x, 0) + 1);
            }
            else if(check(x) && x.length() > max){
                map.clear();
                map.put(x, map.getOrDefault(x, 0) + 1);
                max = x.length();
            }
        }
        List<Map.Entry<String,Integer>> list = new ArrayList<>(map.entrySet());
            for(Map.Entry<String, Integer> a : list){
                System.out.println(a.getKey() + " " +a.getValue());
            }
        //}
        //catch(Exception exception){

        //}
    }
}
