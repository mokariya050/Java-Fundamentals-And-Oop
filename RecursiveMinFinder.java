package lab_quetion;
import java.util.Scanner;
public class RecursiveMinFinder {

    public static int findMin(int[] arr, int index) {
            if (index == arr.length - 1)
                return arr[index];
            int min = findMin(arr, index + 1);
            return Math.min(arr[index], min);
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);


            int[] numbers = {12, 5, 9, 3, 15, 8};

            int smallest = findMin(numbers, 0);
            System.out.println("Smallest number in array: " + smallest);

            System.out.print("Enter an integer: ");
            int userInput = scanner.nextInt();
            int product = userInput * smallest;
            System.out.println("Product of entered number and smallest value: " + product);

            scanner.close();
        }
    }


