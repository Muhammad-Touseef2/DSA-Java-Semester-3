//Binary Search

public class BinarySearch{
    public static int bSearch(int[] array, int target){
        int start = 0;
        int end = array.length-1;
        int mid;

        while(start <= end){
           mid = (start + end)/2;
           if (array[mid] == target) {
            return mid;
           } 
           else {
            if (target < array[mid]) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
           }
        }
        return -1;
    }
    public static void main(String[] args){
        int array[] = {-1, 0, 3, 4, 5, 9, 12};

        int ans = bSearch(array, 5);
        System.out.println("The index of target number is: " + ans);
    }
}