import java.util.*;
public class phanso {
    public class ps{
        private long tu;
        private long mau;
        public ps(long tu, long mau){
            this.tu = tu;
            this.mau = mau;
            rutgon();
        }
        private void rutgon(){
            long gcd = UCLN(Math.abs(tu), Math.abs(mau));
            tu /= gcd;
            mau /= gcd;
        }

        private long UCLN(long a, long b){
            if(b == 0) return a;
            return UCLN(b, a % b);
        }
        public void xuat(){
            System.out.println(tu + "/" + mau);
        }
    }

    public static void main(String[] args) {
        phanso outer = new phanso();
        Scanner sc = new Scanner(System.in);
        long tu = sc.nextLong();
        long mau = sc.nextLong();
        if (tu <= 0 || mau <= 0) return;
        ps ps = outer.new ps(tu, mau);
        ps.xuat();
    }
}
