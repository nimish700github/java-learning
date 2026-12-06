package XcodeXNishchal_LogicBuilding.WithLoops.doWhileLoopPhase2;

import java.util.Scanner;

public class _11_HCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First num");
        int num1 = sc.nextInt();
        System.out.println("Enter second num");
        int num2 = sc.nextInt();
        int HCF = 1;
        int i = 1;
        do{
            if (num1%i==0 && num2%i==0){
                HCF = i;
            }
            i++;
        }while(i<=num1 && i<=num2);
        System.out.println("HCF of "+num1+" and "+num2+" is: "+ HCF);
    }
}
