package XcodeXNishchal_LogicBuilding.WithLoops.ForLoopPhase3;

import java.util.Scanner;

public class _14_HCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter Second number: ");
        int num2 = sc.nextInt();
        int smaller;
        if(num1 < num2)
            smaller = num1;
        else
            smaller = num2;
        int hcf = 1;
        for (int i = 1; i < smaller; i++) {
            if(num1 % i == 0 && num2 % i == 0)
                hcf = i;
        }
        System.out.println("HCF = " + hcf);
    }
}
