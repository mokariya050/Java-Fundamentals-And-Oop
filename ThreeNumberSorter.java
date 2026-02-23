package lab_quetion;
import java.util.Scanner;

public class ThreeNumberSorter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number:");
       int a=sc.nextInt();
        System.out.println("enter second number:");
       int b=sc.nextInt();
        System.out.println("enter third number:");
       int c=sc.nextInt();
       if(a<b){
           int temp=a;
           a=b;
           b=temp;
       }
       if(b<c){
           int temp=b;
           b=c;
           c=temp;
       }
       if(a<b){
           int temp=a;
           a=b;
           b=temp;
       }
        System.out.println(a+","+b+","+c);
    }

}
