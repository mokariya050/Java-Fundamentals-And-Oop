package lab_quetion;
import java.util.*;

public class OddParityMatrix {
    static boolean check(int arr[][]){
        for(int i=0;i<6;i++){
            int row=0;
            int column=0;
            for(int j=0;j<6;j++){
                if(arr[i][j]==1){
                    row++;
                }
                if(arr[j][i]==1){
                    column++;
                }
            }
            if(row%2==0 || column%2==0){
                return false;
            }
        }
        return true;
    }
    static void print(int arr[][]){
        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Random r = new Random();
        int arr[][] = new int[6][6];
        System.out.println("every rows and columns have odd number of 1's:");
        while (true) {
            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {
                    arr[i][j] = r.nextInt(2);
                }
            }
            if(check(arr)){
                print(arr);
                break;
            }
        }
    }
}










