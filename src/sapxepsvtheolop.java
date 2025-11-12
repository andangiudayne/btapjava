import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class sapxepsvtheolop {
    public static class SV{
        private String msv, ten, lop,email;
        public SV(String msv, String ten, String lop, String email){
            this.msv = msv;
            this.ten = ten;
            this.lop = lop;
            this.email = email;
        }
        @Override
        public String toString(){
            return msv + " " + ten + " " + lop +" "+ email;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SV> arr = new ArrayList<>();
        for(int i = 0; i < n; i++){
            String msv = sc.nextLine();
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();
            arr.add(new SV(msv, ten, lop, email));
        }
        arr.sort(new Comparator<SV>() {
            public int compare(SV o1, SV o2){
                if(!o1.lop.equals(o2.lop)){
                    return o1.lop.compareTo(o2.lop);
                }
                else{
                        return o1.msv.compareTo(o2.msv);
                }
            }
        });
        for( SV x : arr){
            System.out.println(x);
        }
    }
    
}
