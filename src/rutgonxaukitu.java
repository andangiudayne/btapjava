import java.util.*;
public class rutgonxaukitu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(!st.empty() && st.peek() == c){
                st.pop();
            }
            else{
                st.push(c);
            }
        }
        StringBuilder ans = new StringBuilder();
        for(char x : st){
            ans.append(x);
        }
        if(ans.length() == 0){
            System.out.println("Empty String");
        }
        else{
            String kqua = ans.toString();
            System.out.println(kqua);
        }


    }
}
