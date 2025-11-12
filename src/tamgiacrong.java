import java.util.*;
public class tamgiacrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n - i; j++){
                 System.out.print(" ");
            }
            if(i == 1){ 
                System.out.print("*");
            }
            else if(i < n){
                System.out.print("*");
                for(int j = 1; j <= 2 * i - 3; j++){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            else{
                for(int j = 1; j <=2 * i - 1; j++){
                    System.out.print("*");
                }
            }
            System.out.println("");
        }
        
    }
}
