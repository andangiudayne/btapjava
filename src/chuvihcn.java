import java.util.*;
public class chuvihcn {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if( a <= 0 || b <= 0){
            System.out.println(0);
        }
        else{
            long dientich = 1l * a * b;
            long chuvi = 1l * (a + b) * 2;
            System.out.print(chuvi +" "+ dientich);
        }
    }
    
}
