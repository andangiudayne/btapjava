import java.util.*;
public class nhap6 {
    public interface IShape {
        double getArea();
        double getPerimeter();
    }

    public static class Rectangle implements IShape{
        private double width, height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public double getArea() {
            return width * height;
        }

        @Override
        public double getPerimeter() {
            return 2 * (width + height);
        }
    }
    public static class Circle implements IShape{
       private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double getArea() {
            return 3.14 * radius * radius;
        }

        @Override
        public double getPerimeter() {
            return 2 * 3.14 * radius;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IShape i = new Rectangle(4, 5);
        System.out.println("Rectangle area: " + i.getArea());
        System.out.println("Rectangle perimeter: " + i.getPerimeter());

        i = new Circle(3);
        System.out.println("Circle area: " + i.getArea());
        System.out.println("Circle perimeter: " + i.getPerimeter());

    }
}
