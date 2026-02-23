package lab_quetion;
import java.util.Scanner;

public class PyramidPattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter rows:");
        int r=sc.nextInt();
        for(int i=1;i<=r;i++){
            //spaces
            for(int j=1;j<=r-i;j++){
                System.out.print(" ");
            }
            //big triangle
            for(int k=i;k>=1;k--){
                System.out.print(k);
            }
            //small triangle
            for(int l=2;l<=i;l++){
                System.out.print(l);
            }
            System.out.println();
        }

    }
}
