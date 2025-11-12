import java.util.*;

public class nhap7 {
    public interface IEMPLOYEE {
        int calculateSalary();
        String getName();
    }

    public static abstract class Employee implements IEMPLOYEE {
        private String name;
        private int pay;

        public Employee(String name, int pay) {
            setName(name);
            setPay(pay);
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            if (name.isEmpty()) {
                System.out.println("ten khong hop le");
            } else {
                this.name = name;
            }
        }

        public int getPay() {
            return pay;
        }

        public void setPay(int pay) {
            if (pay < 0) {
                System.out.println("muc luong khong hop le");
            } else {
                this.pay = pay;
            }
        }

        public abstract int calculateSalary();

        public void displayInfo() {
            System.out.println("Ten: " + name);
            System.out.println("Luong moi gio: " + pay + " VND/gio");
        }
    }

    public static class PartTime extends Employee {
        private int workingHours;

        public PartTime(String name, int pay, int workingHours) {
            super(name, pay);
            if (workingHours < 0) {
                System.out.println("so gio lam khong hop le");
            } else {
                this.workingHours = workingHours;
            }
        }

        @Override
        public int calculateSalary() {
            return getPay() * workingHours;
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("So gio lam trong thang: " + workingHours);
        }
    }

    public static class FullTime extends Employee {
        private int hoursPerDay = 8;
        private int workingDaysPerMonth = 22;

        public FullTime(String name, int pay) {
            super(name, pay);
        }

        public void setHoursPerDay(int h) {
            if (h > 0) hoursPerDay = h;
        }

        public void setWorkingDaysPerMonth(int d) {
            if (d > 0) workingDaysPerMonth = d;
        }

        @Override
        public int calculateSalary() {
            return getPay() * hoursPerDay * workingDaysPerMonth;
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Gio lam moi ngay: " + hoursPerDay);
            System.out.println("So ngay lam/thang: " + workingDaysPerMonth);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten nhan vien Full-Time: ");
        String nameF = sc.nextLine();
        System.out.print("Nhap luong moi gio (VND): ");
        int payF = sc.nextInt();
        FullTime F = new FullTime(nameF, payF);
        System.out.println("\n--- Thong tin nhan vien Full-Time ---");
        F.displayInfo();
        System.out.println("Luong thang cua " + F.getName() + ": " + F.calculateSalary() + " VND");

        sc.nextLine();

        System.out.print("\nNhap ten nhan vien Part-Time: ");
        String nameP = sc.nextLine();
        System.out.print("Nhap luong moi gio (VND): ");
        int payP = sc.nextInt();
        System.out.print("Nhap so gio lam trong thang: ");
        int hours = sc.nextInt();
        PartTime P = new PartTime(nameP, payP, hours);
        System.out.println("\n--- Thong tin nhan vien Part-Time ---");
        P.displayInfo();
        System.out.println("Luong thang cua " + P.getName() + ": " + P.calculateSalary() + " VND");
    }
}
