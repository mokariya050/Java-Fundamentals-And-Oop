package lab_quetion;
import java.util.Scanner;
public class EquationSolver {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter first equation coefficient of x:");
        double a1=sc.nextDouble();
        System.out.println("enter first equation coefficient of y:");
        double a2=sc.nextDouble();
        System.out.println("enter first equation answer:");
        double a3=sc.nextDouble();
        System.out.println("enter  second equation coefficient of x:");
        double b1=sc.nextDouble();
        System.out.println("enter second equation coefficient of y:");
        double b2=sc.nextDouble();
        System.out.println("enter second equation answer:");
        double b3=sc.nextDouble();
        double x=((a3*b2)-(a2*b3))/((a1*b2)-(a2*b1));
        System.out.println("value of x is:"+x);
        double y=((a1*b3)-(a3*b1))/((a1*b2)-(a2*b1));
        System.out.println("value of y is:"+y);


    }

}
