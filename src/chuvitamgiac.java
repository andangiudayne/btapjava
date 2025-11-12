    import java.util.*;
    public class chuvitamgiac {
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
            public double getX(){
                return x;
            }
            public double getY(){
                return y;
            }
            public double tinh(Point secondPoint){
                return Math.sqrt(Math.pow(this.x - secondPoint.x, 2) + Math.pow(this.y - secondPoint.y, 2));
            }

        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();
            while(t-- > 0){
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
                if(AB + AC <= BC ||  AB + BC <= AC || AC + BC <= AB){
                    System.out.println("INVALID");
                }
                else{
                double chuvi = AB + AC + BC;
                System.out.printf("%.3f\n", chuvi);
                }
            }
        }
    }
