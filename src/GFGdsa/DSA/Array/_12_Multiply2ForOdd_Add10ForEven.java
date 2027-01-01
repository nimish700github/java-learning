package GFGdsa.DSA.Array;

import java.util.Arrays;

public class _12_Multiply2ForOdd_Add10ForEven {
    public static void main(String[] args) {
        int[] arr = {2,4,3,8,5};
        int[] y = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if(i%2 != 0)
                y[i] = arr[i] * 2;
            else
                y[i] = arr[i] + 10;
        }
//        _12_Multiply2ForOdd_Add10ForEven obj = new _12_Multiply2ForOdd_Add10ForEven();
//        obj.print(arr); //If ststic not used in print()
//        obj.print(y);
        print(arr);
        print(y);
    }
    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
