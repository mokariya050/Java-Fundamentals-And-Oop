package lab_quetion;

import java.util.Scanner;

public class DecimalNumberParser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your decimal number: ");
        String str = sc.nextLine();
        str=str.replaceAll("\\s","");

        int pointIndex = str.indexOf('.');
        if(pointIndex!=-1){
            try {
                String integerPart = str.substring(0, pointIndex);
                String fractionPart = str.substring(pointIndex + 1);

                System.out.println("Integer part: "+ integerPart);
                System.out.println("Fractional part: " +fractionPart+"/"+(int)Math.pow(10,pointIndex));
            } catch (Exception e) {
                System.out.println("Error processing the input: " + e.getMessage());
            }
        }

        if (pointIndex == -1) {
            System.out.println("your Integer number is:"+str);
            System.out.println("no fraction number is found!");
        }
    }
}
