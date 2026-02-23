package lab_quetion;
import java.util.*;

public class RandomNumberTable {
    public static void main(String[] args) {
        Random r=new Random(1000);

        for(int i=1;i<=100;i++){
            int rand_no =  r.nextInt(1,50);
            System.out.print(rand_no+ "  ");

            if(i%10 == 0){
                System.out.println();
            }
        }
    }
}

