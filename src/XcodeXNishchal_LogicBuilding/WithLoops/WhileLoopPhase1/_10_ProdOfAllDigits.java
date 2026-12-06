package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _10_ProdOfAllDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int Prod = 1;
        while(n > 0){
            Prod *= n%10;
            n /= 10;
        }

        System.out.println(Prod);
    }
}
