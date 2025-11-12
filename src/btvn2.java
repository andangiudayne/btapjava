import java.util.*;
public class btvn2 {
    public interface IEMPLOYEE {
        int calculateSalary();
        String getName();
    }
    public static abstract class Employee implements IEMPLOYEE{
        private String name;
        private int pay;
        public Employee(String name, int pay){
            //this.name = name;
            //this.pay = pay;
            setName(name);
            setPay(pay);
        }
        public String getName(){
            return name;
        }
        public void setName(String name){
            if (name.isEmpty()){
                System.out.println("ten khong hop le");
            }
            else{
                this.name = name;
            }
        }
        public int getPay(){
            return pay;
        }
        public void setPay(int pay){
            if(pay < 0){
                System.out.println("khong hop le");
            }
            else{
                this.pay = pay;
            }
        }
        public abstract int calculateSalary();
        public void display(){
            System.out.println("ten cua no :" + getName());
            System.out.println("tien cua no lam trong 1h :" + getPay());
        }

    }
    public static class PartTime extends Employee{
        private int workingHours;
        public PartTime(String name, int pay, int workingHours){
            super(name, pay);
            if(workingHours < 0){
                System.out.println("may bi duoi viec");
            }
            else{
                this.workingHours = workingHours;
            }
        }
        @Override
        public int calculateSalary(){
            return getPay() * workingHours;
        }
        @Override
        public void display(){
            super.display();
            System.out.println("so gio may lam duoc :" + workingHours);
        }
    }
    public static class FullTime extends Employee{
        private int hoursPerDay = 8;
        private int workingDaysPerMonth = 22;
        public FullTime(String name, int pay){
            super(name, pay);
        }
        public void setHoursPerDay(int h) { 
            if (h > 0) hoursPerDay = h; 
        }

        public void setWorkingDaysPerMonth(int d) { 
            if (d > 0) workingDaysPerMonth = d; 
        }
        @Override
        public int calculateSalary(){
            return getPay() * hoursPerDay * workingDaysPerMonth;
        }
        @Override
        public void display(){
            super.display();
            System.out.println("so gio lam moi ngay :" + hoursPerDay);
            System.out.println("so ngay di lam :" + workingDaysPerMonth);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("nhap thang lam part time :");
        String nameF = sc.nextLine();
        System.out.printf("nhap so luong phai tra cho no moi gio :");
        int payF = sc.nextInt();
        FullTime F = new FullTime(nameF, payF);
        F.display();
        System.out.println("Luong cua ("+ F.getName()+ "): " + F.calculateSalary()); 
        System.err.println("");


        sc.nextLine();
        System.out.printf("nhap ten nguoi lam part time :");
        String nameP = sc.nextLine();
        System.out.printf("nhap so luong phai tra cho no moi gio :");
        int payP = sc.nextInt();
        System.out.printf("nhap so gio lam viec trong thang :");
        int hours = sc.nextInt();
        PartTime P = new PartTime(nameP, payP, hours);
        P.display();
        System.out.println("Luong cua ("+ P.getName()+ "): " + P.calculateSalary());

    }
}
