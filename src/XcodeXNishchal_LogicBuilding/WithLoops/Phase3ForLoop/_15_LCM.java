package XcodeXNishchal_LogicBuilding.WithLoops.Phase3ForLoop;

import java.util.Scanner;

public class _15_LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int larger;

        if (a > b) {
            larger = a;
        } else {
            larger = b;
        }

        int lcm = larger;

        for (int i = larger; ; i++) {
            if (i % a == 0 && i % b == 0) {
                lcm = i;
                break;
            }
        }

        System.out.println("LCM = " + lcm);
    }
}
