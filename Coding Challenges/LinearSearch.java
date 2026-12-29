// Linear search

// Find a target number and return its index, or -1.

public class LinearSearch {

    public static int linearSearch(int[] numbers, int target) {
        for (int i=0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        
        return -1;
    }

    public static void main(String args[]) {
        int[] numbers = {14, 7, 22, 3, 19};
        int target = 22;

        int index = linearSearch(numbers, target);

        System.out.println(index);

    }
}