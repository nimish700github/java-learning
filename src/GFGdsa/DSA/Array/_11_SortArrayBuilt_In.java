package GFGdsa.DSA.Array;

import java.util.Arrays;

public class _11_SortArrayBuilt_In {
    public static void main(String[] args) {
        //sort - ascending order
        int[] arr = {4,1,7,5,-3,20,2};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
