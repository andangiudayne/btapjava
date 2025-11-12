import java.util.*;
public class dientichtamgaic {
    public static class Point{
        private double x, y;
        public Point(double x, double y){
            this.x = x;
            this.y = y;
        }
        public Point(Point P){
            this.x = P.x;
            this.y = P.y;
        }
        public double tinh(Point seconfPoint){
            return Math.sqrt(Math.pow(this.x - seconfPoint.x, 2) + Math.pow(this.y - seconfPoint.y, 2));
        }
        public double getX(){
            return x;
        }
        public double getY(){
            return y;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            double x1 = sc.nextDouble();
            double y1 = sc.nextDouble();
            double x2 = sc.nextDouble();
            double y2 = sc.nextDouble();
            double x3 = sc.nextDouble();
            double y3 = sc.nextDouble();
            Point A = new Point(x1,y1);
            Point B = new Point(x2,y2);
            Point C = new Point(x3,y3);
            double AB = A.tinh(B);
            double AC = A.tinh(C);
            double BC = B.tinh(C);
            if( AB + AC <= BC ||  AB + BC <= AC || AC + BC <= AB){
                System.out.println("INVALID");
            }
            else{
                //double S = 1.0/4 * Math.sqrt((AB + AC + BC ) *(AB + AC - BC )*(AC + BC - AB)*(BC + AB - AC));
                double p = (AB + AC + BC) / 2;
                double S = Math.sqrt(p * (p - AB) * (p - AC) * (p - BC));
                System.out.printf("%.2f\n", S);
            }
        }
    }
}
