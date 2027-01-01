package GFGdsa.DSA.Array;

public class _07_MinElement {
    public static void main(String[] args) {
        int[] arr = {-6,7,8,9,45,6,8};
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<min)
                min = arr[i];
        }
        System.out.println(min);
    }
}
