package corejava.arrays;
import java.util.*;
public class SearchElement2DArray {
    public static void main(String[] args){
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value: ");

        int value = sc.nextInt();

        if(searchElement(arr,value)){
            System.out.println("value found");
        } else {
            System.out.println("value does not exist in an Array");
        }
    }

    public static boolean searchElement(int[][] arr,int value){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if (value == arr[i][j]) {
                    return true;
                }
            }
        }

        return false;
    }
}
