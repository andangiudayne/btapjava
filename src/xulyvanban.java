import java.io.File;
import java.util.*;
public class xulyvanban {
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(new File("D:\\codejava\\project1\\src\\VANBAN.in"));
            //Scanner sc = new Scanner(System.in);
            StringBuilder sb = new StringBuilder();
        
            while (sc.hasNextLine()) {
                sb.append(sc.nextLine()).append(" ");
            }
        
            String s = sb.toString().trim();
            String[] arr = s.split("\\s+");
            for(int i = 0; i < arr.length; i++){
                arr[i] = arr[i].toLowerCase();
            }
            for(int i = 0; i < arr.length; i++){
                if(i == 0){
                    arr[0] = Character.toUpperCase(arr[0].charAt(0)) + arr[0].substring(1);
                }
                if(arr[i].charAt(arr[i].length() - 1) == '.' || arr[i].charAt(arr[i].length() - 1) == '\n' ) {
                    System.out.println(arr[i].substring(0, arr[i].length() - 1) + ".");
    
                    if(i + 1 < arr.length) {
                        arr[i + 1] = Character.toUpperCase(arr[i + 1].charAt(0)) + arr[i + 1].substring(1);
                    }
                } else {
                    System.out.printf(arr[i] + " ");
                }
            }
        }
        catch(Exception exception){

        }


    }
}
