import java.util.*;

public class Account {
    private String stk;
    private String ten;
    private String cccd;
    private int soDu;
    private static int dem = 1;

    public Account(String ten, String cccd) {
        this.ten = ten;
        this.cccd = cccd;
        this.stk = String.format("%05d", dem++);
        this.soDu = 0;
    }

    public String getStk() {
        return stk;
    }

    public String getTen() {
        return ten;
    }

    public String getCccd() {
        return cccd;
    }

    public int getSoDu() {
        return soDu;
    }

    public void guiTien(int tien) {
        if (tien > 0) {
            soDu += tien;
            System.out.println("Da gui " + tien + " vao tai khoan " + stk);
        } else {
            System.out.println("So tien gui khong hop le!");
        }
    }

    public void rutTien(int tien) {
        if (tien > 0 && tien <= soDu) {
            soDu -= tien;
            System.out.println("Da rut " + tien + " tu tai khoan " + stk);
        } else {
            System.out.println("Khong du tien hoac so tien rut khong hop le!");
        }
    }

    public void hienThi() {
        System.out.println("Thong tin tai khoan:");
        System.out.println("STK: " + stk);
        System.out.println("Ten: " + ten);
        System.out.println("CCCD: " + cccd);
        System.out.println("So du: " + soDu);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account> ds = new ArrayList<>();

        System.out.print("Nhap so luong tai khoan: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin tai khoan thu " + (i + 1) + ":");
            System.out.print("Ten: ");
            String ten = sc.nextLine();
            System.out.print("CCCD: ");
            String cccd = sc.nextLine();
            ds.add(new Account(ten, cccd));
        }

        boolean tiepTuc = true;
        while (tiepTuc) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Hien thi thong tin tat ca tai khoan");
            System.out.println("2. Gui tien");
            System.out.println("3. Rut tien");
            System.out.println("4. Tim tai khoan theo CCCD");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    for (Account a : ds) {
                        a.hienThi();
                    }
                    break;

                case 2:
                    System.out.print("Nhap CCCD: ");
                    String c1 = sc.nextLine();
                    System.out.print("Nhap so tien gui: ");
                    int g = Integer.parseInt(sc.nextLine());
                    boolean tim1 = false;
                    for (Account a : ds) {
                        if (a.getCccd().equals(c1)) {
                            a.guiTien(g);
                            tim1 = true;
                            break;
                        }
                    }
                    if (!tim1) System.out.println("Khong tim thay tai khoan!");
                    break;

                case 3:
                    System.out.print("Nhap CCCD: ");
                    String c2 = sc.nextLine();
                    System.out.print("Nhap so tien rut: ");
                    int r = Integer.parseInt(sc.nextLine());
                    boolean tim2 = false;
                    for (Account a : ds) {
                        if (a.getCccd().equals(c2)) {
                            a.rutTien(r);
                            tim2 = true;
                            break;
                        }
                    }
                    if (!tim2) System.out.println("Khong tim thay tai khoan!");
                    break;

                case 4:
                    System.out.print("Nhap CCCD: ");
                    String c3 = sc.nextLine();
                    boolean tim3 = false;
                    for (Account a : ds) {
                        if (a.getCccd().equals(c3)) {
                            a.hienThi();
                            tim3 = true;
                            break;
                        }
                    }
                    if (!tim3) System.out.println("Khong tim thay tai khoan!");
                    break;

                case 0:
                    tiepTuc = false;
                    System.out.println("Da thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }

    }
}
