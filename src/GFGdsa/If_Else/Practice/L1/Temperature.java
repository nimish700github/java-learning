package GFGdsa.If_Else.Practice.L1;

import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Temperature: ");
        double Temp = sc.nextDouble();
        if(Temp < 20) System.out.println("Cold");
        else if (Temp >= 20 && Temp <= 30) System.out.println("Warm");
        else System.out.println("Hot");
    }
}
