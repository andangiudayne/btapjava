import java.util.*;
public class tinhkhoangcach {
    static class Point{
        private double x, y;
        public Point(){
            this.x = 0;
            this.y = 0;
        }
        public Point(double x, double y){
            this.x = x; 
            this.y = y;
        }
        public Point(Point P){
            this.x = P.x;
            this.y = P.y; 
        }
        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }
        public double distance(Point secondPoint) {
            return Math.sqrt(Math.pow(this.x - secondPoint.x, 2) + Math.pow(this.y - secondPoint.y, 2));
        }

        public static double distance(Point p1, Point p2) {
            return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
            }
        }
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-->0) {
            double x1 = sc.nextDouble();
            double y1 = sc.nextDouble();
            double x2 = sc.nextDouble();
            double y2 = sc.nextDouble();
            Point p1 = new Point(x1,y1);
            Point p2 = new Point(x2,y2);
            double d = Point.distance(p1, p2);
            System.out.printf("%.4f\n", d);

            
        }
    }
}
