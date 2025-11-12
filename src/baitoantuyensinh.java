import java.util.Scanner;

public class baitoantuyensinh {
    public static class Information {
        private String msv, ten;
        private double toan, ly, hoa;

        public Information(String msv, String ten, double toan, double ly, double hoa) {
            this.msv = msv;
            this.ten = ten;
            this.toan = toan;
            this.ly = ly;
            this.hoa = hoa;
        }

        public double uutien() {
            String x = msv.substring(0, 3);
            if (x.equals("KV1")) return 0.5;
            else if (x.equals("KV2")) return 1.0;
            else return 2.5;
        }

        public double tongKhongUuTien() {
            return toan * 2 + ly + hoa;
        }

        public String ketqua() {
            return (tongKhongUuTien() + uutien() >= 24) ? "TRUNG TUYEN" : "TRUOT";
        }

        private String format(double x) {
            if (x == (int) x) return String.valueOf((int) x);
            return String.valueOf(x);
        }

        public void xuat() {
            System.out.println(msv + " " + ten + " "
                    + format(uutien()) + " "
                    + format(tongKhongUuTien()) + " "
                    + ketqua());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String msv = sc.nextLine();
        String ten = sc.nextLine();
        double toan = sc.nextDouble();
        double ly = sc.nextDouble();
        double hoa = sc.nextDouble();
        Information ts = new Information(msv, ten, toan, ly, hoa);
        ts.xuat();
    }
}
