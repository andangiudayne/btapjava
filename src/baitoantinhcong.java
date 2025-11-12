import java.util.*;
public class baitoantinhcong {
    public static class Information{
        private String mnv, hvt, chuc;
        private int lcb, snc;
        public Information(String mnv, String hvt, int lcb, int snc, String chuc){
            this.mnv = mnv;
            this.hvt = hvt;
            this.chuc = chuc;
            this.lcb = lcb;
            this.snc = snc;
        }
        public int luongthang(){
            return lcb * snc;
        }
        public int pc(){
            if(chuc.equals("GD")){
                return 250000;
            }
            else if(chuc.equals("PGD")){
                return 200000;
            }
            else if(chuc.equals("TP")){
                return 180000;
            }
            else{
                return 150000;
            }
        }
        public int luongthuong(){
            if(snc >= 25){
                return luongthang() * 20/100;
            }
            else if(snc >= 22){
                return luongthang() * 10/100;
            }
            else{
                return 0;
            }
        }
        public int luongtong(){
            return luongthang() + luongthuong() + pc();
        }
        public void xuat(){
            System.out.println(mnv + " " + hvt + " " + luongthang() +" " + luongthuong()  + " "+ pc() +" "+ luongtong() );
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String mnv = "NV01";
        String hvt = sc.nextLine();
        int lcb = sc.nextInt();
        int snc = sc.nextInt();
        sc.nextLine();
        String chuc = sc.nextLine();
        Information information = new Information(mnv, hvt, lcb, snc, chuc);
        information.xuat();
            
    }
    
}