package GFGdsa.If_Else;

import java.util.Scanner;

public class CompPerimeterArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int perimeter, area;
        System.out.print("Enter Length: ");
        int len = sc.nextInt();
        System.out.print("Enter Breadth: ");
        int brth= sc.nextInt();

        perimeter = 2*(len + brth);
        area = len * brth;
        if (area > perimeter) System.out.println("Area is greater than perimeter");
        else System.out.println("Perimeter is greater than Area");

    }
}
