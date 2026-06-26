package corejava.arrays;

public class CheckSortedArray {
    public static void main(String[] args){
        int[] arr = {2,4,1,6};

        if(isArrSorted(arr)){
            System.out.println("Array is Sorted");
        } else {
            System.out.println("Array is unSorted");
        }
    }

    public static boolean isArrSorted(int[] arr){
        if (arr == null){
            throw new IllegalArgumentException("Array can't be null");
        }
        for(int i=1; i<arr.length; i++){
            if(arr[i-1] > arr[i]){
                return false;
            }
        }
        return true;
    }

}
