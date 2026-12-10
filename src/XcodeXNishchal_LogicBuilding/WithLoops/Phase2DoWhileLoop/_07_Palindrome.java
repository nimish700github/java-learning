package XcodeXNishchal_LogicBuilding.WithLoops.Phase2DoWhileLoop;

import java.util.Scanner;

public class _07_Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int org = num;
        int rev = 0;
        do {
            rev *= 10;
            rev += num%10;
            num /= 10;
        } while (num != 0);
        if (rev == org) {
            System.out.println("Its Palindrome");
        }
        else System.out.println("Not Palindrome");
    }
}
