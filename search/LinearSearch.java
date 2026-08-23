public class LinearSearch{

    public static boolean isPresent(int[] arr, int search){
        
        for(int i=0; i<arr.length; i++){
            if(arr[i] == search){
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args){

        int []arr = {1, 2, 3, 4, 5};

        System.out.println("Element is Present : " + isPresent(arr, 4)); //true
        System.out.println("Element is Present : " + isPresent(arr, 7)); //false
        
    }
}