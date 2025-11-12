import java.io.File;
import java.util.*;
public class danhsachmonthi {
    public static class thi{
        private String mm, ten, hinhthuc;
        public thi(String mm, String ten, String hinhthuc){
            this.mm = mm;
            this.ten = ten;
            this.hinhthuc = hinhthuc; 
        }
        public String getMm(){
            return mm;
        }
        public String getTen(){
            return ten;
        }
        public String getHinhthuc(){
            return hinhthuc;
        }
        public String toString() {
            return mm + " " + ten + " " + hinhthuc;
        }
    }
    public static void main(String[] args) {
        try {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<thi> ds = new ArrayList<>();
        for(int i = 0; i < t; i++){
            String mm = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String hinhthuc = sc.nextLine().trim();
            ds.add(new thi(mm, ten, hinhthuc));
        }
        Collections.sort(ds, new Comparator<thi>() {
            public int compare(thi o1, thi o2){
                return o1.getMm().compareTo(o2.getMm());
            }       
        });
        for(thi x : ds){
            System.out.println(x);
        }   
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
