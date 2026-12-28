// Binary search

// Binary search finds a target in a sorted array in O(log n) time.

public class BinarySearch {

    public static int binarySearch(int numbers[], int value) {

        int left = 0;
        int right = numbers.length - 1;
        // int mid = (left + right) / 2 ;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if(numbers[mid] == value) {
                return mid;
            }
            else if (numbers[mid] < value) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
 

        return -1;
    }

    public static void main(String args[]) {
        int numbers[] = {1, 12, 23, 34, 45, 56, 67, 78, 89, 90};

        // input = 45 || 78
        
        int ans1 = binarySearch(numbers, 45);
        int ans2 = binarySearch(numbers, 78);

        System.out.println("Index of 45: " + ans1); // Output: 4
        System.out.println("Index of 78: " + ans2); // Output: 7
    }
}