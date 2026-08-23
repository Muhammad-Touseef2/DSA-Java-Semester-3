// Array objects are in heap
// Heap objects are not continuous
// Array may not be continuous -> Depends on JVM

import java.util.Arrays;

// public class Array {

//     public static void main(String[] args) {

//         int array[] = {1, 2, 3, 4, 5};

//         // Traversing
//         for(int i = 0; i < array.length; i++) {
//             System.out.println(array[i]);
//         }

//         // Searching
//         int target = 5;

//         for(int i = 0; i < array.length; i++) {

//             if(array[i] == target) {
//                 System.out.println("Element is found");
//             }
//             else {
//                 System.out.println("Element is not found");
//             }
//         }

//         // Count element
//         int count = 0;

//         for(int i = 0; i < array.length; i++) {
//             count++;
//         }

//         // Insertion
//         int dest[] = new int[6];

//         System.arraycopy(array, 0, dest, 0, array.length);

//         // Add at last
//         // dest[5] = 87;

//         // for(int i = 0; i < dest.length; i++) {
//         //     System.out.println(dest[i]);
//         // }

//         // Add at first
//         dest[0] = 7;

//         for(int i = 0; i < dest.length - 1; i++) {
//             dest[i] = dest[i + 1];
//         }

//         System.out.println("Print new array");

//         for(int i = 0; i < dest.length; i++) {
//             System.out.println(dest[i]);
//         }
//     }
// }


// Insertion
// public class Array {

//     public static int[] insertion(int array[], int pos, int val) {

//         if(pos < 0 || pos > array.length) {
//             System.out.println("INVALID INDEX");
//         }

//         int newArray[] = new int[array.length + 1];

//         for(int i = 0; i < pos; i++) {
//             newArray[i] = array[i];
//         }

//         newArray[pos] = val;

//         for(int j = pos; j < array.length; j++) {
//             newArray[j + 1] = array[j];
//         }

//         return newArray;
//     }

//     public static void main(String[] args) {

//         int array[] = new int[4];

//         array[0] = 1;
//         array[1] = 2;
//         array[2] = 3;
//         array[3] = 5;

//         array = insertion(array, 3, 4);

//         System.out.print(Arrays.toString(array));
//     }
// }


// Deletion
// public class Array {

//     public static int[] deletion(int array[], int val) {

//         int newArray[] = new int[array.length - 1];
//         int findIndex = -1;

//         // Calculate index of val that you want to delete
//         for(int i = 0; i < array.length; i++) {

//             if(array[i] == val) {
//                 findIndex = i;
//                 break;
//             }
//         }

//         if(findIndex == -1) {
//             System.out.println("INVALID VALUE");
//             return array;
//         }

//         for(int i = 0; i < findIndex; i++) {
//             newArray[i] = array[i];
//         }

//         for(int j = findIndex + 1; j < array.length; j++) {
//             newArray[j - 1] = array[j];
//         }

//         return newArray;
//     }

//     public static void main(String[] args) {

//         int arr[] = {1, 2, 3, 5, 4};

//         arr = deletion(arr, 5);
//         System.out.println(Arrays.toString(arr));

//         arr = deletion(arr, 9);
//         System.out.println(Arrays.toString(arr));
//     }
// }


// Reverse one dimensional array
// import java.util.*;

// public class Array {

//     public static void reverse(int[] array, int index, int[] newArray) {

//         if(index == -1) {
//             System.out.println(Arrays.toString(newArray));
//             return;
//         }

//         int number = array[index];

//         newArray[array.length - 1 - index] = number;

//         reverse(array, index - 1, newArray);
//     }

//     public static void main(String[] args) {

//         int array[] = {1, 2, 3};
//         int newArray[] = new int[array.length];

//         reverse(array, array.length - 1, newArray);
//     }
// }


// Sub-array
import java.util.Arrays;

public class Array {

    public static int[] subArray(int[] array, int start, int end) {

        int[] newArray = new int[end - start + 1];

        for(int i = start; i <= end; i++) {
            newArray[i - start] = array[i];
        }

        return newArray;
    }

    public static void main(String[] args) {

        int array[] = {1, 2, 3, 4, 5, 6, 7, 8};

        int start = 1;
        int end = 5;

        int[] result = subArray(array, start, end);

        System.out.println(Arrays.toString(result));
    }
}