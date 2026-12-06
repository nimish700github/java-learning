package XcodeXNishchal_LogicBuilding.WithLoops.WhileLoopPhase1;

import java.util.Scanner;

public class _18_PrimeNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        for (int i = 2; i < n; i++) {
            if(n%i == 0){
                count++;
            }
        }
        if(count == 0){
            System.out.println("Prime No.");
        }
        else System.out.println("Composite No.");
    }
}
