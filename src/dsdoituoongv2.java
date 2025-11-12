import java.util.*;

public class dsdoituoongv2 {
    public static class information {
        private String ma, ten, lop, sinh;
        private double diem;

        public information() {
            this.ma = "";
            this.ten = "";
            this.lop = "";
            this.sinh = "";
            this.diem = 0;
        }

        public information(String ma, String ten, String lop, String sinh, double diem) {
            this.ma = ma;
            this.ten = ten;
            this.lop = lop;
            this.sinh = sinh;
            this.diem = diem;
        }

        public String chuanhoa2(String s) {
            String[] parts = s.trim().toLowerCase().split("\\s+");
            String ten = "";
            for (int i = 0; i < parts.length; i++) {
                ten += Character.toUpperCase(parts[i].charAt(0)) + parts[i].substring(1) + " ";
            }
            return ten.trim();
        }

        public String chuanhoa(String s) {
            String[] parts = s.split("/");
            String day = String.format("%02d", Integer.parseInt(parts[0]));
            String month = String.format("%02d", Integer.parseInt(parts[1]));
            String year = parts[2];
            return day + "/" + month + "/" + year;
        }

        @Override
        public String toString() {
            return ma + " " + chuanhoa2(ten) + " " + lop + " " + chuanhoa(sinh) + " " + String.format("%.2f", diem);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        ArrayList<information> arr = new ArrayList<>();
        int id = 0;

        while (T-- > 0) {
            String ma = "B20DCCN" + String.format("%03d", ++id);
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            String sinh = sc.nextLine();
            double diem = Double.parseDouble(sc.nextLine());
            arr.add(new information(ma, ten, lop, sinh, diem));
        }

        for (information x : arr) {
            System.out.println(x);
        }
    }
}