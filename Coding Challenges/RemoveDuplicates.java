// Create a new array containing only unique values.

// Intermediate

import java.sql.Array;
import java.util.*;

public class RemoveDuplicates {

    public static int[] uniqueValues(int[] arr) {

        Set<Integer> seen = new LinkedHashSet<>();

        for (int val : arr) {
            seen.add(val);
        }

        int[] result = new int[seen.size()];

        int i = 0;

        for(int val : seen) {
            result[i++] = val;
        }  

        return result;
    }

    public static void main(String[] args) {
        
        int[] input = {4, 2, 4, 5, 2, 9, 5};

        int[] unique = uniqueValues(input);
        
        System.out.print(Arrays.toString(unique));
    }
}