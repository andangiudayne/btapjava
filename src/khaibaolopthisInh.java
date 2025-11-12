import java.util.*;
public class khaibaolopthisInh {
    public static class khaibao{
        private String ten, sinh;
        private double diem1, diem2, diem3;
        public khaibao(String ten, String sinh, double diem1, double diem2, double diem3 ){
            this.ten = ten;
            this.sinh = sinh;
            this.diem1 = diem1;
            this.diem2 = diem2;
            this.diem3 = diem3;
        }
        public double tong(double diem1, double diem2, double diem3){
            return diem1 + diem2 + diem3;
        }
        public void xuat(){
            System.out.println(ten + " " + sinh + " " + tong(diem1, diem2, diem3));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine();
        String sinh = sc.nextLine();
        double diem1 = sc.nextDouble();
        double diem2 = sc.nextDouble();
        double diem3 = sc.nextDouble();
        khaibao khaibao = new khaibao(ten, sinh, diem1, diem2, diem3);
        khaibao.xuat();
    }
}
