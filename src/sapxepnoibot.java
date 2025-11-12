import java.util.*;
public class sapxepnoibot {
    Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[205];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        for(int i = 0; i < n - 1; i ++){
            boolean swapped = false;
            for(int j = 0; j < n - i - 1; j++){
                if(a[j] > a[j + 1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
            System.out.printf("Buoc %d: ", i + 1);
            for(int c = 0; c < n; c++){
                System.out.print(a[c] + " ");
            }
            System.out.println("");
        }
    }
}
