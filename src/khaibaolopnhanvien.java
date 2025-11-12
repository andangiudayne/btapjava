import java.util.*;
public class khaibaolopnhanvien {
    public static class khaibao{
        private String mnv, ten, sex,date, add, mst, time;
        public khaibao(String mnv, String ten, String sex, String date,String add, String mst, String time){
            this.mnv = mnv;
            this.ten = ten;
            this.sex = sex;
            this.date = date;
            this.add = add;
            this.mst = mst;
            this.time = time;
        }
        public String chuanhoa(String s){
            String[] parts = s.split("/");
            String day = String.format("%02d", Integer.parseInt(parts[0]));
            String month = String.format("%02d", Integer.parseInt(parts[1]));
            String year = parts[2];
            return day + " " + month +" "+ year;
        }
        public void xuat(){
            System.out.println(mnv + " " + ten + " " + sex + " " + date + " " + add + " " + mst + " " + time);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String mnv = "00001";
        String ten = sc.nextLine();
        String sex = sc.nextLine();
        String date = sc.nextLine();
        String add = sc.nextLine();
        String mst = sc.nextLine();
        String time = sc.nextLine();
        khaibao khaibao = new khaibao(mnv, ten, sex, date, add, mst, time);
        khaibao.xuat();

        
    }

}
