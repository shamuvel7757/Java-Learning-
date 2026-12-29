// Bubble sort

// Sort an array without using Arrays.sort().

// Advanced

public class BubbleSort {

    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        for(int i=0; i<n; i++) {
            boolean swapped =  false;

            for(int j=0; j<n-1-i; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] numbers = {5, 4, 1, 2};

        bubbleSort(numbers);

        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }
}