package GFGdsa.If_Else;

import java.util.Scanner;

public class QuadrantLocation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X-coordinate: ");
        int x = sc.nextInt();
        System.out.print("Enter Y-coordinate: ");
        int y = sc.nextInt();
        if (x==0 && y==0) System.out.println("Origin");
        else if ((x>0 || x<0) && y==0) {
            System.out.println("X-axis");
        }else if ((y>0 || y<0) && x==0) {
            System.out.println("Y-axis");
        } else if (x>0 && y>0) {
            System.out.println("1st Quadrant");
        }else if (x<0 && y>0) {
            System.out.println("2nd Quadrant");
        }else if (x<0 && y<0) {
            System.out.println("3rd Quadrant");
        }else System.out.println("4th Quadrant");

    }
}
