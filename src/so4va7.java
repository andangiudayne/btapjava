import java.util.*;
public class so4va7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int dem4 = 0;
        int dem7 = 0;
        for(int i = 0; i < s.length(); i++){
            if (s.charAt(i) == '4') {
                dem4++;
            }
            if(s.charAt(i) == '7'){
                dem7++;
            }
        }
        if(dem4 + dem7 == 4 || dem4 + dem7 == 7){
            System.out.print("YES");
        }
        else{
            System.out.print("NO");
        }
    }
}
