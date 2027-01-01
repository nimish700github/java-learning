package GFGdsa.DSA.Array;

public class _09_PassingArrayToMethods {
    public static void main(String[] args) {
        int x[] = {10,3,29,38};
        System.out.println(x[2]);
        change(x);//arrays gets change but not variable
        System.out.println(x[2]);
    }
    public static void change(int[] x){
        x[2] = 99;
    }

}
