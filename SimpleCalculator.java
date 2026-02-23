package lab_quetion;
import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your expression like (3+5):");
        String str=sc.nextLine();
        str=str.replaceAll("\\s","");
        int operator_index=-1;
        char operator=' ';
        for(int i=0;i<str.length();i++){
            if((str.charAt(i))=='+' || str.charAt(i)=='-' || str.charAt(i)=='/' || str.charAt(i)=='*'){
                operator_index=i;
                operator=str.charAt(i);
                break;
            }

        }
        if(operator_index==-1){
            System.out.println("invalid operation");
        }
        else{
          int  num1=Integer.valueOf(str.substring(0,operator_index));
          int  num2=Integer.valueOf(str.substring(operator_index+1));
            switch (operator){
                case '+':
                    System.out.println("result:"+(num1+num2));
                    break;
                case '-':
                    System.out.println("result:"+(num1-num2));
                    break;
                case '*':
                    System.out.println("result:"+(num1*num2));
                    break;
                case '/':
                    try{
                        System.out.println("result:"+(num1/num2));
                    }
                    catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    System.out.println("this code is for +-*/ operator");
            }
        }

    }
}






