package corejava.arrays;

public class ArrayPalindrome {
    public static void main(String[] args){
        int[] arr = {2,4,6,6,4,2};
        if(isPalindrome(arr)){
            System.out.println("Array is Palindrome");
        } else {
            System.out.println("Array is not Palindrome");
        }
    }

    public static boolean isPalindrome(int[] arr){
        int left = 0;
        int right = arr.length - 1;

        while(left < right){
            if(arr[left] != arr[right]){
                return false;
            }

            left++;
            right--;
        }
        return true;
    }
}
