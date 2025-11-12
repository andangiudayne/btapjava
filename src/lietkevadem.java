import java.io.File;
import java.util.*;
public class lietkevadem {
    static boolean check(String s){
        for(int i = 0; i < s.length() - 1; i++){
            if(s.charAt(i) > s.charAt(i + 1)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        //try{
        //Scanner sc = new Scanner(new File("D:\\codejava\\project1\\src\\VANBAN.in"));
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map =  new LinkedHashMap<>();
        while(sc.hasNext()){
            String x = sc.next();
            if(check(x)){
                map.put(x, map.getOrDefault(x, 0) + 1);
            }
        }
        List<Map.Entry<String,Integer>> list = new ArrayList<>(map.entrySet());
        list.sort( new Comparator<Map.Entry<String,Integer>>() {
            public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b ){
                if (!a.getValue().equals(b.getValue())) {
                    return b.getValue() - a.getValue();
                }
                return 0;
            }
        });
        for(Map.Entry<String, Integer> x : list){
            System.out.println(x.getKey() + " " + x.getValue());
        }
    //}
    //catch(Exception exception){

    //}
    }
}
