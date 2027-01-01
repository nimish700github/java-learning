package GFGdsa.DSA.Array;

import java.util.Scanner;

public class _13_SearchInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2,4,6,8,5};
        System.out.println("Enter the number to search");
        int n = sc.nextInt();
        boolean flag = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == n) {
                flag = true;
                break;
            }
        }
        if (flag == true) System.out.println("Exists");
        else System.out.println("doesn't exists");
    }
}
