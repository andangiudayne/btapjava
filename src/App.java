import java.util.*;
public class App {
    public static class Account{
        private static int nextId = 1000;
        private String id,cccd, ten , stk;
        private int sd;

        public Account(String ten, String cccd, String stk, int sd){
        this.id = String.valueOf(nextId++);
        this.ten = ten;
        this.cccd = cccd;
        this.stk = stk;
        this.sd = sd;
        }
        public Account(){
            this.id = String.valueOf(nextId++);
            this.ten = "";
            this.cccd = "";
            this.stk = "";
            this.sd = 0;
        }
        public String getcccd(){
            return this.cccd;
        }
        public void setcccd(String cccd){
            this.cccd = cccd;
        }
        public String getid(){
            return this.id;
        }
        public String getten(){
            return this.ten;
        }
        public void setten(String ten){
            this.ten = ten;
        }
        public int getsd(){
            return this.sd;
        }
        public void deposit(int amount){
            if( amount <= 0){
                System.out.println("so tien gui ko hop le");
                return;
            }
            else{
                sd+= amount;
                System.out.println("Gui tien thanh cong!");
            }
        }
        public void withdraw(int amount){
            if(amount <= 0){
                System.out.println("so tien rut ko hop le");
                return;
            }
            else if( sd < amount){
                System.out.println("so tien rut ko hop le");
            }
            else{
                sd = sd - amount;
                System.out.println("rut tien thanh cong");
            }
        }
        public void display() {
        System.out.println("Id: " + id);
        System.out.println("CCCD: " + cccd);
        System.out.println("STK: " + stk);
        System.out.println("Name: " + ten);
        System.out.println("Balance: " + sd);
    }
        
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Account acc = null;
        ArrayList<Account> ds = new ArrayList<>();
        while (true) {
            System.out.println("\n============================");
            System.out.println("QUAN LY TAI KHOAN NGAN HANG");
            System.out.println("============================");
            System.out.println("1. Mo tai khoan moi");
            System.out.println("2. Gui tien vao tai khoan");
            System.out.println("3. Rut tien tu tai khoan");
            System.out.println("4. Hien thi thong tin tai khoan");
            System.out.println("5. Doi ten chu tai khoan");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("nhap ten tk: ");
                    String name = sc.nextLine();
                    String cccd;
                    while(true){
                        System.out.print("nhap cccd cua ban: ");
                        cccd = sc.nextLine();
                        boolean hople = cccd.matches("\\d{12}");
                        boolean trung = false;
                        for(Account a : ds){
                            if(a.getcccd().equals(cccd)){
                                trung = true;
                                break;
                            }
                        }
                        if(!hople){
                            System.out.println("cccd chi co 12 so nhap lai");
                        }
                        else if(trung){
                            System.out.println("cccd khong hop le vi trung hay nhap lai");
                        }
                        else{
                            break;
                        }
                    }
                    System.out.print("nhap stk: ");
                    String stk = sc.nextLine();
                    System.out.print("nhap so du ban dau: ");
                    int sd;
                    while(true){
                        System.err.print("nhap so du: ");
                        sd = sc.nextInt();
                        sc.nextLine();
                        if(sd <= 50000){
                            System.out.println("can co 50000 trong tk de lam phi duy tri tk");
                        }
                        else{
                            break;
                        }
                    }
                    acc = new Account(name, cccd, stk, sd);
                    ds.add(acc);
                    System.out.println("Mo tai khoan thanh cong! " + acc.getid());

                    break;
                case 2:
                    System.out.print("Nhap CCCD tai khoan can gui tien: ");
                    String cccdGui = sc.nextLine();
                    Account accGui = null;
                    for (Account a : ds) {
                        if (a.getcccd().equals(cccdGui)) {
                            accGui = a;
                            break;
                        }
                    }
                    if (accGui == null) {
                        System.out.println("Khong tim thay tai khoan voi CCCD da cho.");
                    } else {
                        System.out.print("Nhap so tien can gui: ");
                        int soTienGui = sc.nextInt();
                        accGui.deposit(soTienGui);
                    }
                    break;
                case 3:
                    System.out.print("Nhap CCCD tai khoan can rut tien: ");
                    String cccdRut = sc.nextLine();
                    Account accRut = null;
                    for (Account a : ds) {
                        if (a.getcccd().equals(cccdRut)) {
                            accRut = a;
                            break;
                        }
                    }
                    if (accRut == null) {
                        System.out.println("Khong tim thay tai khoan voi CCCD da cho.");
                    } else {
                        System.out.print("Nhap so tien can rut: ");
                        int soTienRut = sc.nextInt();
                        accRut.withdraw(soTienRut);
                    }
                    break;
                case 4:
                    System.out.print("Nhap CCCD tai khoan can hien thi: ");
                    String cccdHienThi = sc.nextLine();
                    Account accHienThi = null;
                    for (Account a : ds) {
                        if (a.getcccd().equals(cccdHienThi)) {
                            accHienThi = a;
                            break;
                        }
                    }
                    if (accHienThi == null) {
                        System.out.println("Khong tim thay tai khoan voi CCCD da cho.");
                    } else {
                        accHienThi.display();
                    }
                    break;
                case 5:
                    System.out.print("Nhap CCCD tai khoan can doi ten: ");
                    String cccdDoiTen = sc.nextLine();
                    Account accDoiTen = null;
                    for (Account a : ds) {
                        if (a.getcccd().equals(cccdDoiTen)) {
                            accDoiTen = a;
                            break;
                        }
                    }
                    if (accDoiTen == null) {
                        System.out.println("Khong tim thay tai khoan voi CCCD da cho.");
                    } else {
                        System.out.print("Nhap ten moi: ");
                        String tenMoi = sc.nextLine();
                        accDoiTen.setten(tenMoi);
                        System.out.println("doi ten thanh cong");
                    }
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    break;
            }
        }

    }
}
