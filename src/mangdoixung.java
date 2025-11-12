import java.util.Scanner;

public class mangdoixung {
    public static void main(String[] args){
       Scanner sc =  new Scanner(System.in);
       int T = sc.nextInt();
       while(T-- > 0 ){
        boolean check = true;
        int n = sc.nextInt();
        int a[] = new int[100];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        for(int i = 0; i < n/2; i++ ){
            if(a[i] != a[n - i - 1 ]){
                check = false;
                break;
            }
        }
        if(check == true){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");

        }
       }

    }
    
    
}