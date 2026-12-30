package GFGdsa.DSA.Array;

public class _06_MaxElement {
    public static void main(String[] args) {
        int[] arr = {-6,7,8,9,45,6,8};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max)
                max = arr[i];
        }
        System.out.println(max);
    }
}
