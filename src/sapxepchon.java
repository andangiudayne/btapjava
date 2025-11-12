import java.util.*;
public class sapxepchon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[105];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        for(int i = 0; i < n - 1; i++){
            int min_pos = i;
            for(int j = i + 1; j < n; j++){
                if(a[j] < a[min_pos]){
                    min_pos = j;
                }
            }
            int temp = a[i];
            a[i] = a[min_pos];
            a[min_pos] = temp;
            System.out.printf("Buoc %d: ", i + 1);
            for(int c = 0; c < n; c++){
                System.out.print(a[c]+" ");
            }
            System.out.println("");
        }
    }
}
