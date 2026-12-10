package GFGdsa.If_Else.Practice.L1;

import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st Number");
        int a = sc.nextInt();
        System.out.println("Enter 2nd Number");
        int b = sc.nextInt();
        System.out.println("Enter 3rd Number");
        int c = sc.nextInt();
        int largest = a;
        if(b > largest)
            largest = b;
        if (c > largest)
            largest = c;
        System.out.println("Largest is: "+largest);
    }
}
