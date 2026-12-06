package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _26_HCForGCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First num");
        int num1 = sc.nextInt();
        System.out.println("Enter second num");
        int num2 = sc.nextInt();
        int HCF = 1;
        int i = 1;
        while(i<=num1 && i<=num2){
            if (num1%i==0 && num2%i==0){
                HCF = i;
            }
            i++;
        }
        System.out.println("HCF of "+num1+" and "+num2+" is: "+ HCF);
    }
}
