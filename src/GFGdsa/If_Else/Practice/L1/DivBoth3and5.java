package GFGdsa.If_Else.Practice.L1;

import java.util.Scanner;

public class DivBoth3and5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        if(n%3==0 && n%5==0) System.out.println("Div by both");
        else System.out.println("Not div by both");
    }
}
