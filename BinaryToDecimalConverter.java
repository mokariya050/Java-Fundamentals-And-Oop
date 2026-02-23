package lab_quetion;
import java.util.Scanner;

public class BinaryToDecimalConverter {
    static void decimal_string(String str) throws NumberFormatException{
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!='0' && str.charAt(i)!='1'){
            throw new NumberFormatException("your String is invalid.");
            }
        }
        int sum=0;
        int pw=1;
        for(int i=str.length()-1;i>=0;i--){
            int bit=str.charAt(i)-'0';
            sum+=bit*pw;
            pw*=2;
        }

        System.out.println("your decimal number is:"+sum);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number in binary form (e.g.,101):");
        String str=sc.nextLine();
        str=str.replaceAll("\\s","");
        try{
            decimal_string(str);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
