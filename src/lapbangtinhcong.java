import java.util.*;

public class lapbangtinhcong {
    public static class NhanVien {
        private String mnv, hvt, chuc;
        private int lcb, snc;

        public NhanVien(int id, String hvt, int lcb, int snc, String chuc) {
            this.mnv = String.format("NV%02d", id);
            this.hvt = hvt;
            this.chuc = chuc;
            this.lcb = lcb;
            this.snc = snc;
        }

        public int luongThang() {
            return lcb * snc;
        }

        public int phuCap() {
            switch (chuc) {
                case "GD": return 250000;
                case "PGD": return 200000;
                case "TP": return 180000;
                default: return 150000;
            }
        }

        public int thuong() {
            if (snc >= 25) return luongThang() * 20 / 100;
            if (snc >= 22) return luongThang() * 10 / 100;
            return 0;
        }

        public int tongLuong() {
            return luongThang() + thuong() + phuCap();
        }

        @Override
        public String toString() {
            return mnv + " " + hvt + " " + luongThang() + " " 
                   + thuong() + " " + phuCap() + " " + tongLuong();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<NhanVien> ds = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String hvt = sc.nextLine();
            int lcb = Integer.parseInt(sc.nextLine());
            int snc = Integer.parseInt(sc.nextLine());
            String chuc = sc.nextLine();
            ds.add(new NhanVien(i, hvt, lcb, snc, chuc));
        }

        for (NhanVien nv : ds) {
            System.out.println(nv);
        }
    }
}
