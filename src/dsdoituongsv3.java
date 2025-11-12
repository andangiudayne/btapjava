import java.util.*;
public class dsdoituongsv3 {
    public static class SV{
        private String msv, ten, lop, sinh;
        private double diem;
        
        public SV(){
            this.msv = "";
            this.ten = "";
            this.lop = "";
            this.sinh = "";
            this.diem = 0; 
        }
        public SV(String msv, String ten, String lop, String sinh, double diem){
            this.msv = msv;
            this.ten = ten;
            this.lop = lop;
            this.sinh = sinh;
            this.diem = diem;
        }
        public String chuanhoa(String s){
            String[] parts = s.split("/");
            String day = String.format("%02d", Integer.parseInt(parts[0]));
            String month = String.format("%02d", Integer.parseInt(parts[1]));
            String year = parts[2];
            return day + "/" + month + "/" + year;
        }
        public String chuanhoaten(String s){
            String ten = "";
            String[] a = s.trim().toLowerCase().split("\\s+");
            for(int i = 0; i < a.length; i ++){
                ten += Character.toUpperCase(a[i].charAt(0)) + a[i].substring(1) + " ";
            }
            return ten.trim();
        }
        @Override
        public String toString(){
            return msv + " " + chuanhoaten(ten) + " " + lop + " " + chuanhoa(sinh) + " " + String.format("%.2f", diem);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        ArrayList<SV> arr = new ArrayList<>();
        int id = 0;
        while(T-->0){
            String msv = "B20DCCN" + String.format("%03d", ++id);
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            String sinh = sc.nextLine();
            double diem = Double.parseDouble(sc.nextLine());
            arr.add(new SV(msv, ten, lop, sinh, diem));
        }
        Collections.sort(arr, new Comparator<SV>() {
            public int compare(SV o1, SV o2){
                if(o1.diem < o2.diem){
                    return 1;
                }
                else if (o1.diem > o2.diem){
                    return -1;
                }
                else{
                    return 0;
                }
            }
        });
        for(SV x : arr){
            System.out.println(x);
        }

    }


}
