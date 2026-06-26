package corejava.arrays;

public class MergeSortedArrays {

    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};

        int[] result = mergeSortedArray(arr1, arr2);

        printArray(result);
    }

    public static int[] mergeSortedArray(int[] arr1, int[] arr2) {

        if (arr1 == null || arr2 == null) {
            throw new IllegalArgumentException("Array can't be null");
        }

        int[] arr3 = new int[arr1.length + arr2.length];

        int i = 0; // arr1 pointer
        int j = 0; // arr2 pointer
        int k = 0; // arr3 pointer

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] <= arr2[j]) {
                arr3[k] = arr1[i];
                i++;
            } else {
                arr3[k] = arr2[j];
                j++;
            }

            k++;
        }

        while (i < arr1.length) {
            arr3[k] = arr1[i];
            i++;
            k++;
        }

        while (j < arr2.length) {
            arr3[k] = arr2[j];
            j++;
            k++;
        }

        return arr3;
    }

    public static void printArray(int[] arr) {

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}