public class TwoDArray{
    public static void traverseForward(int[][] arr){

        System.out.println("Print 2d Array");

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){ //arr[i] mean specific row ki length
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printRev(int[][] arr){
        
        System.out.println("Print Reverse of Two Dimensional Array");

        for(int i=arr.length-1; i>=0; i--){
            for(int j= arr[i].length - 1; j>=0; j--){
                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void printTranspose(int[][] arr){

        System.out.println("Transpose of Matrix is : ");

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){

        int arr[][] = {

            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}

        };

        traverseForward(arr);
        printRev(arr);
        printTranspose(arr);
    }
}