import java.util.*;
public class dsdoituongsv1 {

    public static class information{
        private String msv, ten, lop, sinh;
        private double diem;
        private static int id = 0;
        public information( String msv, String ten, String lop, String sinh, double diem){
            this.msv = msv;
            this.ten = ten;
            this.lop = lop;
            this.sinh = sinh;
            this.diem = diem;
        }
        public void input(){
            Scanner sc = new Scanner(System.in);
            msv = "B20DCCN" + String.format("%03d", ++id);
            ten = sc.nextLine();
            lop = sc.nextLine();
            sinh = sc.nextLine();
            diem = sc.nextDouble();
            
        }
        public void setmsv(String msv){
            this.msv = msv;
        }
        public String chuanhoa(String s){
            String[] parts = s.split("/");
            String day = String.format("%02d", Integer.parseInt(parts[0]));
            String month = String.format("%02d", Integer.parseInt(parts[1]));
            String year = parts[2];
            return day + "/" + month + "/" + year;
        }
        public void xuat(){
            System.out.println(msv + " " + ten +" "+ lop+" " + chuanhoa(sinh) +" "+ String.format("%.2f", diem));
        }
        public information(){
            msv = "";
            ten = "";
            lop = "";
            sinh = "";
            diem = 0;
        }
        @Override
        public String toString(){
            return String.format("%s %s %s %s %.2f",msv, ten, lop, chuanhoa(sinh),diem );
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //String msv = "B20DCCN001";
        //String ten = sc.nextLine();
        //String lop = sc.nextLine();
        //String sinh = sc.nextLine();
        //double diem = sc.nextDouble();
        //information information = new information(msv, ten, lop, sinh, diem);
        //information.xuat();
        int n = sc.nextInt();
        sc.nextLine(); 
        information[] arr = new information[n];
        for(int i = 0; i < n; i++){
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            String sinh = sc.nextLine();
            double diem = Double.parseDouble(sc.nextLine());
            arr[i] = new information("", ten, lop, sinh, diem);
            arr[i].setmsv("B20DCCN" + String.format("%03d", i + 1));
        }
        for(int i = 0; i < n; i++){
            //arr[i].xuat();
            System.out.println(arr[i]);
        }
    }
}