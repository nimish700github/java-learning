package GFGdsa.If_Else.Practice;

import java.util.Scanner;

public class LeastOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd number: ");
        int c = sc.nextInt();
        if(a<b){
            if(a<c)
                System.out.println(a);
            else System.out.println(c);
        }
        else {
            if (b<c)
                System.out.println(b);
            else System.out.println(c);
        }
    }
}
//        if(a<=c && a<=b)
//            System.out.println(a);
//        else if (b<=c && b<=a) {
//            System.out.println(b);
//        }
//        else
//            System.out.println(c);