package GFGdsa.Loops;

import java.util.Scanner;

public class PairPrinting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i < n ; i++) {
            System.out.println(i);
            System.out.println(n);
            n--;
        }
    }
}
