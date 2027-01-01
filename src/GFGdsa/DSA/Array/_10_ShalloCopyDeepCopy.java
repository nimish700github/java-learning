package GFGdsa.DSA.Array;

import java.util.Arrays;

public class _10_ShalloCopyDeepCopy {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40};
        int[] x = arr;//x is shallow copy of arr
        x[0] = 100;
        System.out.println(x[0]);
        System.out.println("*****************");
        int[] y = Arrays.copyOf(arr,arr.length);//Deep Copy
        y[1]=100;
        System.out.println(y[1]);
        System.out.println(arr[1]);
    }
}
