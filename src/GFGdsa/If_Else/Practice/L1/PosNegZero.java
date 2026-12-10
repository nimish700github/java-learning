package GFGdsa.If_Else.Practice.L1;

import java.util.Scanner;

public class PosNegZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        sc.close();
        if(n > 0) System.out.println("Positive");
        else if (n < 0) {
            System.out.println("Negative");
        }
        else System.out.println("Zero");
    }
}
