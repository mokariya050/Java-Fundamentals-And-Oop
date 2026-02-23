
package lab_quetion;
import java.util.ArrayList;

public class PolymorphismExample {
    public static class Loan {
        int amount;
        public Loan(int amount) {
            this.amount = amount;
        }
        public String toString() {
            return "Loan amount: " + amount;
        }
    }

    // Date class with toString
    public static class MyDate {
        int day;
        public MyDate(int day) {
            this.day = day;
        }
        public String toString() {
            return "Date: " + day;
        }
    }


    public static class MyString {
        String str;
        public MyString(String str) {
            this.str = str;
        }
        public String toString() {
                return "String: " + str;
        }
    }

    public static class Circle {
        double radius;
        public Circle(double radius) {
            this.radius = radius;
        }
        public String toString() {
            return "Circle radius: " + radius;
        }
    }

    public static void main(String[] args) {
        ArrayList<Object> list = new ArrayList<>();

        Loan loan = new Loan(5000);
        MyDate date = new MyDate(14);
        MyString str = new MyString("My name is Prashant");
        Circle circle = new Circle(7.5);

        list.add(loan);
        list.add(date);
        list.add(str);
        list.add(circle);

        // Display all elements using toString()
        for(Object obj:list){
            System.out.println(obj.toString());

        }
    }
}












