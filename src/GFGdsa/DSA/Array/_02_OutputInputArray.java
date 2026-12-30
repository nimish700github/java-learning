package GFGdsa.DSA.Array;

import java.util.Scanner;

public class _02_OutputInputArray {
    public static void main(String[] args) {
        int[] arr = {5,-5,2,67,89,43};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        //input
        int[] arr1 = new int[7];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 7; i++) {
            arr1[i] = sc.nextInt();
        }
        for (int i = 0; i < 7; i++) {
            System.out.print(arr1[i]);
        }
    }
}
