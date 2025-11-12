import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class dsdoanhnghiepnhansvthuctap {
    public static class SV{
        private String ma, ten;
        private int sl;
        public SV( String ma, String ten, int sl){
            this.ma = ma;
            this.ten = ten;
            this.sl = sl;
        }
        @Override
        public String toString(){
            return String.format("%s %s %d", ma, ten, sl);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SV> arr = new ArrayList<>();
        for(int i = 0; i < n; i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            int sl = Integer.parseInt(sc.nextLine());
            arr.add(new SV(ma, ten, sl));
        }
        arr.sort(new Comparator<SV>() {
            public int compare(SV o1, SV o2){
                if (o1.sl != o2.sl) {
                    return o2.sl - o1.sl; 
                } else {
                    return o1.ma.compareTo(o2.ma); 
                }
            }
        });
        for(SV x : arr){
            System.out.println(x);
        }
    }
}
