package GFGdsa.Loops;

import java.util.Scanner;

public class PowerLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int pow = 1;
        for (int i = b; i > 0 ; i--) {
            pow *= a;
        }
        System.out.println(pow);
    }
}
