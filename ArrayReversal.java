package lab_quetion;
import java.util.Scanner;
  public class ArrayReversal {
      static void revese(int arr[]){
              int i=0;
              int j=arr.length-1;
              while(i<j){
                  int temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
                  j--;
                  i++;
              }
              print(arr);
      }
      static void print(int arr[]){
          for(int i:arr){
              System.out.print(i+" ");
          }
      }
      public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          int arr[]=new int [10];
          System.out.println("enter 10 number:");
          for(int i=0;i<arr.length;i++){
              arr[i]=sc.nextInt();
          }
          System.out.println("revese number is:");
          revese(arr);

      }
}
