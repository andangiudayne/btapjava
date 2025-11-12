import java.util.*;
public class tinhthunhapgv {
    public static class thunhap {
        private String ma, ten;
        private long luong;
        public thunhap(String ma, String ten, long luong){
            this.ma = ma;
            this.ten = ten;
            this.luong = luong;
        }
        public long phucap(String y){
            String tmp = y.substring(0,2);
            if(tmp.equals("HT")) return 2000000;
            else if(tmp.equals("HP")) return 900000;
            else return 500000;
        }
        public long tinhluong(long x, String y){
            int bac = Integer.parseInt(y.substring(y.length() - 2));
            String tmp = y.substring(0,2);
            if(tmp.equals("HT")){
                return x * bac +  2000000;
            }
            else if(tmp.equals("HP")){
                return x * bac + 900000;
            }
            else{
                return x * bac + 500000;
            }
        }
        public void xuat(){
            System.out.println(ma + " " + ten + " "+Integer.parseInt(ma.substring(ma.length() - 2))+" "+phucap(ma)+" " + tinhluong(luong, ma));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ma = sc.nextLine();
        String ten = sc.nextLine();
        long luong = sc.nextLong();
        thunhap thunhap = new thunhap(ma, ten, luong);
        thunhap.xuat();
    }
}
