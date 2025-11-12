import java.util.*;
public class khaibaolopsinhvien {
    public static class khaibao{
        private String msv,ten,lop, sinh;
        private double diemgpa;
        public khaibao(String msv, String ten, String lop, String sinh, double diemgpa){
            this.msv = msv;
            this.ten = ten;
            this.lop = lop;
            this.sinh = sinh;
            this.diemgpa = diemgpa;
        }
        public String ngaysinh(String s) {
            String[] parts = s.split("/");  
            String day = String.format("%02d", Integer.parseInt(parts[0]));   
            String month = String.format("%02d", Integer.parseInt(parts[1]));
            String year = parts[2];
            return day + "/" + month + "/" + year;
        }
        public void xuat(){
            System.out.println(msv + " " + ten +" "+ lop+" " + ngaysinh(sinh) +" "+ String.format("%.2f", diemgpa));
        }

        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String msv = "B20DCCN001";
        String ten = sc.nextLine();
        String lop = sc.nextLine();
        String sinh = sc.nextLine();
        double diemgpa = sc.nextDouble();
        khaibao khaibao = new khaibao(msv, ten, lop, sinh, diemgpa);
        khaibao.xuat();
       
        
    }
}


