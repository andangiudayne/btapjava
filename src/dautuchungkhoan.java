import java.util.*;
public class dautuchungkhoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            for(int i = 0; i < n; i++){
                a[i]= sc.nextInt();
            }
            Stack<Integer> st = new Stack<>();
            for(int i = 0; i < n; i++){
                if(st.empty()){
                    st.push(a[i]);
                    b[i] = i + 1;
                }
                else{

                }
            }
        }
    }
}
