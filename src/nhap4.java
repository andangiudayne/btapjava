import java.util.*;

public class nhap4 {3
    public static void main(String[] args) {
        SuperClass a = new SubClass();
        System.out.println(a.x);
        a.display();
    }
}


class SuperClass {
    int x = 10;

    public void display() {
        System.out.println(x);
    }
}

class SubClass extends SuperClass {
    int x = 20;

    @Override
    public void display() {
        System.out.println(x);
    }
}