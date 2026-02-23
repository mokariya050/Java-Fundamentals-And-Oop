package lab_quetion;
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);

            System.out.print("Enter height In Inches: ");
            double heightInInches = sc.nextDouble();

            System.out.print("Enter weight In pound: ");
            double weightInPound = sc.nextDouble();


            double heightInMeter = heightInInches * 0.0254;
            double weightInKG = weightInPound * 0.45359237;

            double BMI = weightInKG / (heightInMeter * heightInMeter);
            System.out.println("your BMI  is :" + BMI);

        }
    }

