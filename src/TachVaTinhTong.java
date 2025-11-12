import java.io.*;
import java.math.BigInteger;
import java.util.Scanner;

public class TachVaTinhTong {
    public static void main(String[] args) throws IOException {
        try{
            Scanner sc = new Scanner(new File("DATA.in"));
            String s = sc.nextLine();
        while (s.length() > 1) {
            int n = s.length();
            int mid = n / 2; 
            String first = s.substring(0, mid);
            String second = s.substring(mid);

            BigInteger sum = new BigInteger(first).add(new BigInteger(second));
            System.out.println(sum);

            s = sum.toString();
        }
        }
        catch(Exception exception){
            
        }
    }
}
