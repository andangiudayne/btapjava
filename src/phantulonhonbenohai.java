import java.util.*;
public class phantulonhonbenohai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextLong();
            }
            long[] b = new long[n];
            Stack<Long> st = new Stack<>();
            for(int i = n - 1; i >= 0; i--){
                while(!st.empty() && st.peek() <= a[i]){
                    st.pop();
                }
                if(st.empty()){
                    b[i] = -1;
                }
                else{
                    b[i] = st.peek();
                }
                st.push(a[i]);
            }
            for (int i = 0; i < n; i++) {
                System.out.print(b[i] + " ");
            }
            System.out.println();
        }
    }
}
