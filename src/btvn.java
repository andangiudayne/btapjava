import java.util.*;
public class btvn {
    public static class Employee{
        private String name;
        private int salary;
        public Employee(String name, int salary){
            //this.name = name;
            //this.salary = salary;
            Setname(name);
            Setsalary(salary);
        }
        public String Getname(){
            return name;
        }
        public int Getsalary(){
            return salary;
        }
        public void Setname(String name){
            if(name.isEmpty()){
                System.out.println("ten khong hop le");
                return;
            }
            else{
                this.name = name;
            }
        }
        public void Setsalary(int salary){
            if(salary < 0){
                System.out.println("salary ko hop le");
                return;
            }
            else
            this.salary = salary;
        }
        public void display(){
            System.out.println("Name: " + name);
            System.out.println("Salary: " + salary);
        }
    }
    public static class Manager extends Employee{
        private int bonus;
        public Manager(String name, int salary, int bonus){
            super(name, salary);
            //this.bonus = bonus;
            Setbonus(bonus);
        }
        public int Getbonus(){
            return bonus;
        }
        public void Setbonus(int bonus){
            if (bonus < 0){
                System.out.println("Bonus ko hop le");
                return;
            }
            this.bonus = bonus;
        }
        @Override
        public void display(){
            super.display();
            System.out.println("Bonus : " + bonus);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int salary = sc.nextInt();
        int bonus = sc.nextInt();
        Manager mana = new Manager(name, salary, bonus);
        mana.display();
    }
}
