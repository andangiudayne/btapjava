import java.util.*;
public class dsdoituongnv{

    public static class NV{
        private String ma,ten, sex, sinh, addr, mst, day;
        private static int id = 1;  
        public NV(String ten, String sex, String sinh, String addr, String mst, String day){
            this.ma = String.format("%05d", id++);
            this.ten = ten;
            this.sex = sex;
            this.sinh = sinh;
            this.addr = addr;
            this.mst = mst;
            this.day = day;
        }
        public NV(){
            this.ma = String.format("%05d", id++);
            this.ten = "";
            this.sex = "";
            this.sinh = "";
            this.addr = "";
            this.mst = "";
            this.day = "";
        }
        @Override
        public String toString(){
            return String.format("%s %s %s %s %s %s %s", ma, ten, sex, sinh, addr, mst, day);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        ArrayList<NV> arr = new ArrayList<>();
        while(T-->0){
            String ten = sc.nextLine();
            String sex = sc.nextLine();
            String sinh = sc.nextLine();
            String addr = sc.nextLine();
            String mst = sc.nextLine();
            String day = sc.nextLine();
            arr.add(new NV(ten, sex, sinh, addr, mst, day));
        }
        for(NV x : arr){
            System.out.println(x);
        }
    }


}
