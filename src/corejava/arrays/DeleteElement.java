package corejava.arrays;
import java.util.*;
public class DeleteElement {
    public static void main(String[] args){
        int[] arr = {2,3,4,5};
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value to delete: ");
        int value = sc.nextInt();

        deleteArray(arr,value);
    }

    public static void deleteArray(int[] arr, int value){
        if(arr==null){
            throw new IllegalArgumentException("Array can't be null");
        }
        int index = -1;
        //delete Array
        for(int i=0; i<arr.length; i++){
            if(arr[i] == value){
                index = i;
                break;
            }
        }
        if(index == -1){
            System.out.println("Value is invalid");
            return;
        }

        for(int i=index; i<arr.length-1; i++){
            arr[i] = arr[i+1];
        }

        //Print Array
        for(int i=0; i<arr.length-1; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)