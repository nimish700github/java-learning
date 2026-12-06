package Loops;

import java.util.Scanner;

public class ReverseAP {
    public static void main(String[] args) {
        int a = 99, d = 4;

        for (int i = a; a > 0; i--) {
            System.out.print(a + " ");
            a -= d;

        }
    }
}
