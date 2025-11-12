import java.util.*;

public class nhap2 {
    public static class Person {
        private String name, addr;
        private int age;

        // Constructor
        public Person(String name, int age, String addr) {
            //this.name = name;
            //this.age = age;
            //this.addr = addr;
            setName(name);
            setAddr(addr);
            setAge(age);
        }

        // Getter methods
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getAddr() {
            return addr;
        }

        // Setter methods
        public void setName(String name) {
            if(name.isEmpty()){
                System.out.println("Ten khong duoc de trong");
                return;
            }
            else
            this.name = name;
        }

        public void setAge(int age) {
            if(age < 0 || age > 120){
                System.out.println("Tuoi khong hop le");
                return;
            }
            else
            this.age = age;
        }

        public void setAddr(String addr) {
            if(addr.isEmpty()){
                System.out.println("Dia chi khong duoc de trong");
                return;
            }
            else
            this.addr = addr;
        }
        public void display(){
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Address: " + addr);
        }
    }
    public static class Student extends Person{
        private double gpa;

        public Student(double gpa, String name, int age, String addr){
            super(name, age, addr);
            this.gpa = gpa;
        }

        public double getGpa(){
            return this.gpa;
        }

        public void setGpa(double gpa){
            if(gpa < 0 || gpa > 4){
                System.out.println("GPA khong hop le");
                return;
            }
            else
            this.gpa = gpa;
        }
        @Override
        public void display(){
            super.display();
            System.out.println("GPA: " + gpa);
        }
    }
    public static class Teacher extends Person {
        private int salary;

        public Teacher(int salary, String name, int age, String addr) {
            super(name, age, addr);
            setsalary(salary);
        }
        public int getsalary(){
            return this.salary;
        }
        public void setsalary(int salary){
            if(salary < 0){
                System.out.println("Luong khong hop le");
                return;
            }
            else
            this.salary = salary;
        }
        @Override
        public void display(){
            super.display();
            System.out.println("Salary: " + salary);
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // tạo đôú tượng riêng môi lớp
        double gpa = sc.nextDouble();
        sc.nextLine();
        String name = sc.nextLine();
        int age = sc.nextInt();
        sc.nextLine();
        String addr = sc.nextLine();
        Student s = new Student(gpa, name, age, addr);
        s.display();

        int salary = sc.nextInt();
        sc.nextLine();
        String name1 = sc.nextLine();
        int age1 = sc.nextInt();
        sc.nextLine(); 
        String addr1 = sc.nextLine();
        Teacher t = new Teacher(salary, name1, age1, addr1);
        t.display();



        //2 up-casting && down casting
        Person p;
        p = new Student(gpa, name, age, addr);
        p.display();

        p = new Teacher(salary, name1, age1, addr1);
        p.display();
    }

}