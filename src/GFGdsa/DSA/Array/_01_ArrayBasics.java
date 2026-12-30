package GFGdsa.DSA.Array;

public class _01_ArrayBasics {
    public static void main(String[] args) {
        int[] x = {6,19,69,9,171,5};
        //Indexing
        System.out.println(x[5]);
        //Updating elements -mutability
        x[3]=89;
        System.out.println(x[3]);
        int[] arr = new int[4];
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
    }
}
