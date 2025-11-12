import java.util.*;
public class gobanphim1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Stack<Character> stl = new Stack<>();
        Stack<Character> str = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '<' &&  !stl.empty()){
                str.push(stl.pop());
            }
            else if(s.charAt(i) == '>' &&  !str.empty()){
                stl.push(str.pop());
            }
            else if(s.charAt(i) == '-' && !stl.empty()){
                stl.pop();
            }
            else if(s.charAt(i) != '<' && s.charAt(i) != '>' && s.charAt(i) != '-') {
                stl.push(s.charAt(i));
            }
        }
        List<Character> list = new ArrayList<>();
        for(Character x : stl){
            list.add(x);
        }
        //Stack<Character> st = new Stack<>();
        while(!str.empty()){
            list.add(str.pop());
        }
        for(Character x : list){
            System.out.print(x);
        }
    }
}
