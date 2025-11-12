import java.util.*;
public class ktradayngoacdung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while(T-->0){
            String s = sc.nextLine();
            Stack<Character> st = new Stack<>();
            for(int i = 0; i < s.length(); i++){
                if(st.empty()){
                    st.push(s.charAt(i));
                }
                else{
                    if(st.lastElement() == '[' && s.charAt(i) == ']'){
                        st.pop();
                    }
                    else if(st.lastElement() == '(' && s.charAt(i) == ')'){
                        st.pop();
                    }
                    else if(st.lastElement() == '{' && s.charAt(i) == '}'){
                        st.pop();
                    }
                    else{
                        st.push(s.charAt(i));
                    }
                }
            }
            if(st.empty()){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }

        }
    }
}
