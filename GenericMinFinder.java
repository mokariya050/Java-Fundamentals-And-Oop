package lab_quetion;

public class GenericMinFinder {

    public static <T extends Comparable<T>> T findMin(T[][] array) {
            T min = array[0][0];
            for (T[] row : array) {
                for (T item : row) {
                    if (item.compareTo(min) < 0) {
                        min = item;
                    }
                }
            }
            return min;
        }

        public static void main(String[] args) {

            Integer[][] intArray = {
                    {5, 3, 7},
                    {2, 9, 1}
            };
            String[][] strArray = {
                    {"peach", "apple"},
                    {"banana", "cherry"}
            };

            System.out.println("Minimum in Integer array: " + findMin(intArray));
            System.out.println("Minimum in String array: " + findMin(strArray));
        }
    }


