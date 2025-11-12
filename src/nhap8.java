import java.util.*;
public class nhap8 {
    public static class Point{
        private int x,y;
        public Point(int x, int y){
            this.x = x;
            this.y = y;
        }
        public int getX(){
            return x;
        }
        public int getY(){
            return y;
        }
    }
    public static class Line {
        private Point begin;
        private Point end;
        public Line(Point begin, Point end){
            this.begin = begin;
            this.end = end;
        }
        public double getLength(){
            return Math.sqrt(Math.pow((begin.getX()-end.getY()),2) + Math.pow((begin.getY()-end.getY()),2));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Point begin = new Point(sc.nextInt(), sc.nextInt());
        Point end = new Point(sc.nextInt(), sc.nextInt());
        Line line = new Line(begin, end);
        System.out.println("do dai cua doan thang la :" + line.getLength());
    }
}
