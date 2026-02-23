package lab_quetion;
import java.util.Scanner;

public class MeterToFeetConverter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number in meters:");
        double m=sc.nextDouble();
        double f=m*3.28084;
        System.out.println(m+" meters ="+f+" feet");
    }
}
