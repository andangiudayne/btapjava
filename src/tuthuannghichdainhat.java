import java.io.File;
import java.util.*;
public class tuthuannghichdainhat {
    static boolean check(String s){
        for(int i = 0; i < s.length()/2;i++){
            if(s.charAt(i) != s.charAt(s.length() - i - 1)){
                return false;
            }
        }
         return true;
    }
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(System.in);
            Map<String, Integer> map = new LinkedHashMap<String,Integer>();
            int max = 0;
            while(sc.hasNextLine()){
                String s = sc.nextLine()+" ";
                String[] words = s.trim().split("\\s+");
                for(String x : words){
                    if(check(x)){
                        int dem;
                        if(map.containsKey(x)){
                            dem = map.get(x) + 1;
                        }
                        else{
                            dem = 1;
                        }
                        map.put(x, dem);
                        if(x.length() > max){
                            max = x.length();
                        }
                    }
                } 
            }
            Set<Map.Entry<String,Integer>> setentry = map.entrySet();
                for(Map.Entry<String, Integer> entry: setentry){
                    if(entry.getKey().length() == max){
                        System.out.println(entry.getKey()+" " + entry.getValue());
                    }
                }
                
        }
        catch(Exception exception){

        }
    }
}
