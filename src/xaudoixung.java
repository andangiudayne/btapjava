import java.util.*;;
public class xaudoixung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine();
            int dem = 0;
            for(int i = 0; i < s.length()/2; i++){
                if(s.charAt(i) != s.charAt(s.length() - i - 1)){
                    dem++;
                }
            }
            //System.out.println(dem);
            if(dem == 1 || dem == 0 && s.length() % 2 == 1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
