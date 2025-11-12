import java.util.*;
public class solocphat {
    static List<String> list;
    static void tim(int n){
        list = new ArrayList<>();
        list.add("6");
        list.add("8");
        long dem = 2;
        for(int i = 1; i < n; i++){
            int size = list.size();
            for(int j = 0; j < size; j++){
                if(list.get(j).length() == i ){
                    list.add(list.get(j) + "6");
                    list.add(list.get(j) + "8");
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            tim(n);
            Collections.sort(list, new Comparator<String>() {
                public int compare(String x, String y){
                    if(x.length() == y.length()){
                        return y.compareTo(x);
                    }
                    else{
                        return y.length() - x.length();
                    }   
                }
            });
            System.out.println(list.size());
            for(String x : list){
                System.out.print(x + " ");
            }
            System.out.println("");

        }
    }
}
