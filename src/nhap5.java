import java.security.PublicKey;
import java.util.*;
public class nhap5 {
    public abstract static class Person{
        private String name, address;
    public Person(String name, String address){
        //this.name = name;
        //this.address = address;
        Setname(name);
        Setaddress(address);
    }
    public String Getname(){
        return name;
    }
    public void Setname(String name){
        if( name.isEmpty()){
            System.out.println("Ten khong hop le");
        }
        else{
            this.name = name;
        }
    }
    public String Getaddress(){
        return address;
    }
    public void Setaddress(String address){
        if(address.isEmpty()){
            System.out.println("Dia chi khong hop le");
        }
        else{
            this.address = address;
        }
    }
    public abstract void display();
    }
    public static class Employee extends Person{
        private int salary;
        public Employee(String name, String address, int salary){
            super(name, address);
            //this.salary = salary;
            if(salary > 0){
                this.salary = salary;
            }
            else{
                this.salary = 0;
            }
        }
        @Override
        public void display(){
            System.out.println("Name : " + Getname());
            System.out.println("Address : " + Getaddress());
            System.out.println("Salary : " + salary);
        }
    }
    public static class Customer extends Person{
        private int balance;
        public Customer(String name, String address, int balance){
            super(name, address);
            //this.balance = balance;
            if(balance > 0){
                this.balance = balance;
            }
            else{
                this.balance = 0;
            }
        }
        @Override
        public void display(){
            System.out.println("Name : " + Getname());
            System.out.println("Address : " + Getaddress());
            System.out.println("Balance : " + balance);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int salary = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        String address = sc.nextLine();
        Person p = new Employee(name, address, salary);
        p.display();
        int balance = sc.nextInt();
        sc.nextLine();
        String name1 = sc.nextLine();
        String address1 = sc.nextLine();
        p = new Customer(name1, address1, balance);
        p.display();


    }
}