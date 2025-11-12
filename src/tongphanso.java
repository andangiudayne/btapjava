import java.util.Scanner;

public class tongphanso {
    public static class tps{
        private long mau1, mau2, tu1, tu2;
        public tps(long tu1, long mau1, long tu2, long mau2){
            this.tu1 = tu1;
            this.mau1 = mau1;
            this.tu2 = tu2;
            this.mau2 = mau2;
            rutGon1();
            rutGon2();
        }
        private void rutGon1() {
            long g = UCLN(Math.abs(tu1), Math.abs(mau1));
            tu1 /= g;
            mau1 /= g;
        }
        private void rutGon2() {
            long g = UCLN(Math.abs(tu2), Math.abs(mau2));
            tu2 /= g;
            mau2 /= g;
        }
        private long UCLN(long x, long y){
            if(y == 0) return x;
            return UCLN(y, x % y); 
        }
        private long BCNN(long x, long y){
            return x * y / UCLN(x, y);
        }
        private void xuat(){
            long bcnn = BCNN(mau2, mau1);
            tu1 *= bcnn / mau1;
            tu2 *= bcnn / mau2;
            long tuchung =  tu1 + tu2;
             long tmp =UCLN(tuchung,bcnn);
            tuchung /= tmp;
            bcnn /= tmp;
            if (bcnn < 0) { 
                bcnn = -bcnn;
                tuchung = -tuchung;
            }
            System.out.printf(tuchung +"/"+ bcnn);
             
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long tu1 = sc.nextLong();
        long mau1 = sc.nextLong();
        long tu2 = sc.nextLong();
        long mau2 = sc.nextLong();
        if( mau1 == 0 || mau2 == 0){
            return;
        }
        else{
            tps tps = new tps(tu1, mau1, tu2, mau2);
            tps.xuat();
        }

    }
}
